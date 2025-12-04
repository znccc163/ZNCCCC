package com.etc.pattern.observer;

import com.etc.entity.TollRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class TollEventSubject {
    private final List<TollEventObserver> observers = new ArrayList<>();

    public void attach(TollEventObserver observer) {
        observers.add(observer);
        log.info("添加观察者: {}", observer.getClass().getSimpleName());
    }

    public void detach(TollEventObserver observer) {
        observers.remove(observer);
        log.info("移除观察者: {}", observer.getClass().getSimpleName());
    }

    public void notifyObservers(TollRecord record) {
        log.info("通知所有观察者，通行记录ID: {}", record.getId());
        for (TollEventObserver observer : observers) {
            try {
                observer.update(record);
            } catch (Exception e) {
                log.error("观察者执行失败: {}", observer.getClass().getSimpleName(), e);
            }
        }
    }
}
