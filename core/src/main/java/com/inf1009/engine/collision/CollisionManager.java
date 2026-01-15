package com.inf1009.engine.collision;

import com.inf1009.engine.Engine;
import com.inf1009.engine.IManager;
import com.inf1009.engine.component.ColliderComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;

import java.util.List;

/**
 * Must-have: Collision management (detection + resolution).
 *
 * Design highlights (Part 1):
 * - Broadphase (spatial hash grid) to scale beyond O(n^2) naive checks.
 * - Detection and resolution are split into separate strategies.
 * - Collisions are published on the EventBus so any future Logic Engine can react.
 */
public class CollisionManager implements IManager {
    private final Engine engine;

    private final SpatialHashBroadphase broadphase;
    private final CollisionDetector detector;
    private final CollisionResolver resolver;

    private int lastFramePairsTested = 0;
    private int lastFrameCollisions = 0;

    public CollisionManager(Engine engine) {
        this.engine = engine;
        this.broadphase = new SpatialHashBroadphase(48f);
        this.detector = new CollisionDetector();
        this.resolver = new CollisionResolver();
    }

    public int getLastFramePairsTested() { return lastFramePairsTested; }
    public int getLastFrameCollisions() { return lastFrameCollisions; }

    @Override
    public void update(float delta) {
        lastFramePairsTested = 0;
        lastFrameCollisions = 0;

        List<Entity> collidables = engine.getEntityManager().find(
                e -> e.isActive() && e.has(TransformComponent.class) && e.has(ColliderComponent.class)
        );

        broadphase.forEachPair(collidables, (a, b) -> {
            lastFramePairsTested++;
            if (!a.isActive() || !b.isActive()) return;
            if (!detector.overlaps(a, b)) return;

            lastFrameCollisions++;
            engine.getEventBus().publish(new CollisionEvent(a, b));

            // Resolve physically if neither is a trigger
            ColliderComponent ca = a.get(ColliderComponent.class);
            ColliderComponent cb = b.get(ColliderComponent.class);
            boolean trigger = (ca != null && ca.isTrigger) || (cb != null && cb.isTrigger);
            if (!trigger) resolver.resolve(a, b);
        });
    }

    @Override public void render() { }
    @Override public void resize(int width, int height) { }
    @Override public void dispose() { }
}
