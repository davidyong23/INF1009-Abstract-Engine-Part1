package com.inf1009.engine.movement;

import com.inf1009.engine.Engine;
import com.inf1009.engine.IManager;
import com.inf1009.engine.component.MovementComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;

import java.util.List;

/** Must-have: Movement management (generic, component-driven). */
public class MovementManager implements IManager {
    private final Engine engine;

    public MovementManager(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void update(float delta) {
        List<Entity> movers = engine.getEntityManager().find(
                e -> e.has(TransformComponent.class) && e.has(MovementComponent.class)
        );

        for (Entity e : movers) {
            TransformComponent t = e.get(TransformComponent.class);
            MovementComponent m = e.get(MovementComponent.class);
            if (!m.enabled) continue;

            // integrate acceleration
            m.velocity.x += m.acceleration.x * delta;
            m.velocity.y += m.acceleration.y * delta;

            // clamp speed
            float speed2 = m.velocity.len2();
            float max2 = m.maxSpeed * m.maxSpeed;
            if (speed2 > max2) {
                m.velocity.nor().scl(m.maxSpeed);
            }

            // integrate position
            t.position.x += m.velocity.x * delta;
            t.position.y += m.velocity.y * delta;
        }
    }

    @Override public void render() { }
    @Override public void resize(int width, int height) { }
    @Override public void dispose() { }
}
