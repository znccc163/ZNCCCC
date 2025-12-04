package com.etc.pattern.observer;

import com.etc.entity.TollRecord;

public interface TollEventObserver {
    void update(TollRecord record);
}
