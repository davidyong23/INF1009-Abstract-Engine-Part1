package com.inf1009.engine.collision;

import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.inf1009.engine.component.ColliderComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;

/** Collision detection only (separated from resolution). */
public class CollisionDetector {

    public boolean overlaps(Entity a, Entity b) {
        ColliderComponent ca = a.get(ColliderComponent.class);
        ColliderComponent cb = b.get(ColliderComponent.class);
        TransformComponent ta = a.get(TransformComponent.class);
        TransformComponent tb = b.get(TransformComponent.class);
        if (ca == null || cb == null || ta == null || tb == null) return false;

        if (ca.shape == ColliderComponent.Shape.CIRCLE && cb.shape == ColliderComponent.Shape.CIRCLE) {
            float r = ca.radius + cb.radius;
            return ta.position.dst2(tb.position) <= r * r;
        }

        Rectangle ra = toRect(ta.position, ca);
        Rectangle rb = toRect(tb.position, cb);
        return Intersector.overlaps(ra, rb);
    }

    private Rectangle toRect(Vector2 center, ColliderComponent c) {
        float w = (c.shape == ColliderComponent.Shape.RECT) ? c.width : c.radius * 2f;
        float h = (c.shape == ColliderComponent.Shape.RECT) ? c.height : c.radius * 2f;
        return new Rectangle(center.x - w/2f, center.y - h/2f, w, h);
    }
}
