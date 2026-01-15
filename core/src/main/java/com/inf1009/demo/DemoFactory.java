package com.inf1009.demo;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.inf1009.engine.Engine;
import com.inf1009.engine.component.*;
import com.inf1009.engine.entity.Entity;

public class DemoFactory {

    public static Entity createMovingCircle(Engine engine, float x, float y, float radius, Color color) {
        float vx = MathUtils.random(-160f, 160f);
        float vy = MathUtils.random(-160f, 160f);

        Entity e = engine.getEntityManager().createEntity()
                .add(new TransformComponent(x, y))
                .add(new MovementComponent(vx, vy))
                .add(new ColliderComponent().circle(radius))
                .add(new RenderableComponent().circle(radius, color));
        return e;
    }

    public static Entity createStaticRectTrigger(Engine engine, float x, float y, float w, float h, Color color) {
        Entity e = engine.getEntityManager().createEntity()
                .add(new TransformComponent(x, y))
                .add(new ColliderComponent().rect(w, h));
        e.get(ColliderComponent.class).isTrigger = true;
        e.add(new RenderableComponent().rect(w, h, color));
        return e;
    }

    public static Entity createControlledEntity(Engine engine, float x, float y, float size, Color color) {
        Entity e = engine.getEntityManager().createEntity()
                .add(new TransformComponent(x, y))
                .add(new MovementComponent(0, 0))
                .add(new ColliderComponent().rect(size, size))
                .add(new RenderableComponent().rect(size, size, color))
                .addTag("controlled");
        e.get(MovementComponent.class).maxSpeed = 260f;
        return e;
    }

    public static Entity createCollectible(Engine engine, float x, float y, float radius, Color color) {
        Entity e = engine.getEntityManager().createEntity()
                .add(new TransformComponent(x, y))
                .add(new ColliderComponent().circle(radius))
                .add(new RenderableComponent().circle(radius, color))
                .addTag("collectible");
        e.get(ColliderComponent.class).isTrigger = true;
        return e;
    }
}
