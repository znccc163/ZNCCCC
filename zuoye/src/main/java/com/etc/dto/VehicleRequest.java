package com.etc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VehicleRequest {
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotBlank(message = "车牌号不能为空")
    private String plateNumber;

    @NotBlank(message = "车辆类型不能为空")
    private String vehicleType;

    private String brand;
    private String model;
    private String color;
    private String etcCardNo;
}
