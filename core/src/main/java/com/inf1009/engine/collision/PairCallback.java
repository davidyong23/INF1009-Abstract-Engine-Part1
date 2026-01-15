package com.inf1009.engine.collision;

import com.inf1009.engine.entity.Entity;

@FunctionalInterface
public interface PairCallback {
    void accept(Entity a, Entity b);
}
