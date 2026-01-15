package com.inf1009.engine.collision;

import com.badlogic.gdx.math.Vector2;
import com.inf1009.engine.component.ColliderComponent;
import com.inf1009.engine.component.MovementComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;

/** Collision resolution only (generic). */
public class CollisionResolver {

    /**
     * Simple resolution:
     * - If both have movement, bounce by reflecting velocity along separation axis.
     * - If one has movement, push it out and reflect its velocity.
     * - Triggers are not resolved.
     */
    public void resolve(Entity a, Entity b) {
        ColliderComponent ca = a.get(ColliderComponent.class);
        ColliderComponent cb = b.get(ColliderComponent.class);
        if (ca == null || cb == null) return;
        if (ca.isTrigger || cb.isTrigger) return;

        TransformComponent ta = a.get(TransformComponent.class);
        TransformComponent tb = b.get(TransformComponent.class);
        if (ta == null || tb == null) return;

        MovementComponent ma = a.get(MovementComponent.class);
        MovementComponent mb = b.get(MovementComponent.class);

        Vector2 axis = new Vector2(tb.position).sub(ta.position);
        if (axis.isZero(0.0001f)) axis.set(1, 0);
        axis.nor();

        // push apart slightly to avoid sticking (generic)
        float push = 2.5f;
        if (ma != null && (mb == null)) {
            ta.position.add(new Vector2(axis).scl(-push));
            reflect(ma, axis);
        } else if (mb != null && (ma == null)) {
            tb.position.add(new Vector2(axis).scl(push));
            reflect(mb, axis);
        } else if (ma != null && mb != null) {
            ta.position.add(new Vector2(axis).scl(-push/2f));
            tb.position.add(new Vector2(axis).scl(push/2f));
            reflect(ma, axis);
            reflect(mb, new Vector2(axis).scl(-1f));
        }
    }

    private void reflect(MovementComponent m, Vector2 normal) {
        // v' = v - 2(v·n)n
        float dot = m.velocity.dot(normal);
        m.velocity.sub(new Vector2(normal).scl(2f * dot));
    }
}
