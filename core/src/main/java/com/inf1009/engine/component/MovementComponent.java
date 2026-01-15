package com.inf1009.engine.component;

import com.badlogic.gdx.math.Vector2;
import com.inf1009.engine.entity.Component;

/** Generic movement properties. */
public class MovementComponent implements Component {
    public final Vector2 velocity = new Vector2();
    public final Vector2 acceleration = new Vector2();
    public float maxSpeed = 220f;
    public boolean enabled = true;

    public MovementComponent(float vx, float vy) {
        velocity.set(vx, vy);
    }
}
