package com.inf1009.engine.component;

import com.badlogic.gdx.math.Vector2;
import com.inf1009.engine.entity.Component;

public class TransformComponent implements Component {
    public final Vector2 position = new Vector2();
    public float rotationDeg = 0f;
    public float scale = 1f;

    public TransformComponent(float x, float y) {
        position.set(x, y);
    }
}
