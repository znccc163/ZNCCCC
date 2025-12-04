package com.etc.pattern.proxy;

import com.etc.entity.Vehicle;
import com.etc.service.VehicleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service("cachedVehicleService")
@RequiredArgsConstructor
public class CachedVehicleServiceProxy implements VehicleService {

    private final VehicleService realService;
    private final RedisTemplate<String, Object> redisTemplate;
    private static final String CACHE_PREFIX = "vehicle:";
    private static final long CACHE_TIMEOUT = 30; // 30分钟

    @Override
    public Vehicle getVehicleInfo(String plateNumber) {
        String cacheKey = CACHE_PREFIX + plateNumber;

        // 尝试从缓存获取
        Vehicle cached = (Vehicle) redisTemplate.opsForValue().get(cacheKey);
        if (cached != null) {
            log.info("缓存命中: {}", plateNumber);
            return cached;
        }

        // 缓存未命中，从数据库获取
        log.info("缓存未命中，查询数据库: {}", plateNumber);
        Vehicle vehicle = realService.getVehicleInfo(plateNumber);

        // 写入缓存
        if (vehicle != null) {
            redisTemplate.opsForValue().set(cacheKey, vehicle, CACHE_TIMEOUT, TimeUnit.MINUTES);
            log.info("写入缓存: {}", plateNumber);
        }

        return vehicle;
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        // 列表查询不使用缓存
        return realService.getAllVehicles();
    }

    @Override
    public void updateVehicle(Vehicle vehicle) {
        // 更新数据库
        realService.updateVehicle(vehicle);

        // 清除缓存
        String cacheKey = CACHE_PREFIX + vehicle.getPlateNumber();
        redisTemplate.delete(cacheKey);
        log.info("清除缓存: {}", vehicle.getPlateNumber());
    }

    @Override
    public void deleteVehicle(Long id) {
        // 先获取车辆信息
        Vehicle vehicle = realService.getVehicleInfo(id.toString());

        // 删除数据库记录
        realService.deleteVehicle(id);

        // 清除缓存
        if (vehicle != null) {
            String cacheKey = CACHE_PREFIX + vehicle.getPlateNumber();
            redisTemplate.delete(cacheKey);
            log.info("清除缓存: {}", vehicle.getPlateNumber());
        }
    }
}
