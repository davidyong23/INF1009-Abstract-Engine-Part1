package com.inf1009.engine.component;

import com.inf1009.engine.entity.Component;

public class ColliderComponent implements Component {
    public enum Shape { CIRCLE, RECT }

    public Shape shape = Shape.CIRCLE;

    // If CIRCLE: radius used. If RECT: width/height used (centered on transform position).
    public float radius = 12f;
    public float width = 24f;
    public float height = 24f;

    public boolean isTrigger = false; // trigger = detect but do not resolve physically

    public ColliderComponent circle(float radius) {
        this.shape = Shape.CIRCLE;
        this.radius = radius;
        return this;
    }

    public ColliderComponent rect(float w, float h) {
        this.shape = Shape.RECT;
        this.width = w;
        this.height = h;
        return this;
    }
}
