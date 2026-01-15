package com.inf1009.engine.collision;

import com.inf1009.engine.entity.Entity;

/** Published when two colliders overlap. Demo layer decides what to do. */
public class CollisionEvent {
    public final Entity a;
    public final Entity b;

    public CollisionEvent(Entity a, Entity b) {
        this.a = a;
        this.b = b;
    }
}
