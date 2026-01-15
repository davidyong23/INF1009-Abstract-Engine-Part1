package com.inf1009.engine.component;

import com.badlogic.gdx.graphics.Color;
import com.inf1009.engine.entity.Component;

public class RenderableComponent implements Component {
    public enum RenderShape { CIRCLE, RECT }

    public RenderShape renderShape = RenderShape.CIRCLE;
    public final Color color = new Color(1,1,1,1);

    public float radius = 12f;
    public float width = 24f;
    public float height = 24f;

    public RenderableComponent circle(float radius, Color c) {
        renderShape = RenderShape.CIRCLE;
        this.radius = radius;
        if (c != null) color.set(c);
        return this;
    }

    public RenderableComponent rect(float w, float h, Color c) {
        renderShape = RenderShape.RECT;
        this.width = w;
        this.height = h;
        if (c != null) color.set(c);
        return this;
    }
}
