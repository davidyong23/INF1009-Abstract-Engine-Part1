package com.inf1009.demo;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.inf1009.engine.Engine;
import com.inf1009.engine.collision.CollisionEvent;
import com.inf1009.engine.component.MovementComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;
import com.inf1009.engine.scene.AbstractScene;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Arcade-themed demo ONLY to showcase engine capabilities.
 * Engine remains non-contextual; this scene handles all theme rules locally.
 */
public class ArcadeDemoScene extends AbstractScene {
    private Entity controlled;
    private int collected = 0;

    private com.inf1009.engine.EventBus.Subscription collisionSub;

    private final AtomicBoolean up = new AtomicBoolean(false);
    private final AtomicBoolean down = new AtomicBoolean(false);
    private final AtomicBoolean left = new AtomicBoolean(false);
    private final AtomicBoolean right = new AtomicBoolean(false);

    public ArcadeDemoScene(Engine engine) {
        super(engine);
    }

    @Override
    public void onEnter() {
        engine.getEntityManager().removeAll();
        collected = 0;

        float w = engine.getRenderManager().getViewport().getWorldWidth();
        float h = engine.getRenderManager().getViewport().getWorldHeight();

        controlled = DemoFactory.createControlledEntity(engine, w/2f, h/2f, 22f, new Color(0.2f, 0.8f, 1f, 1f));

        // Initial collectibles
        spawnCollectibles(25);

        // Subscribe to collisions (demo decides what to do)
        collisionSub = engine.getEventBus().subscribeHandle(CollisionEvent.class, this::onCollision);

        engine.getRenderManager().setOverlayText(helpText());
    }

    @Override
    public void onExit() {
        if (collisionSub != null) collisionSub.unsubscribe();
        collisionSub = null;
    }

    @Override
    public void update(float delta) {
        // Use raw keys in demo (safe, demo-only)
        up.set(com.badlogic.gdx.Gdx.input.isKeyPressed(Input.Keys.UP));
        down.set(com.badlogic.gdx.Gdx.input.isKeyPressed(Input.Keys.DOWN));
        left.set(com.badlogic.gdx.Gdx.input.isKeyPressed(Input.Keys.LEFT));
        right.set(com.badlogic.gdx.Gdx.input.isKeyPressed(Input.Keys.RIGHT));

        if (com.badlogic.gdx.Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            spawnCollectibles(25);
        }
        if (com.badlogic.gdx.Gdx.input.isKeyJustPressed(Input.Keys.R)) {
            engine.getSceneManager().setScene(new ArcadeDemoScene(engine));
            return;
        }
        if (com.badlogic.gdx.Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            engine.getSceneManager().setScene(new MenuScene(engine));
            return;
        }

        // Control movement (demo rule)
        MovementComponent m = controlled.get(MovementComponent.class);
        if (m != null) {
            float speed = 220f;
            float vx = 0, vy = 0;
            if (up.get()) vy += speed;
            if (down.get()) vy -= speed;
            if (left.get()) vx -= speed;
            if (right.get()) vx += speed;
            m.velocity.set(vx, vy);
        }

        // Keep inside bounds (demo boundary)
        float w = engine.getRenderManager().getViewport().getWorldWidth();
        float h = engine.getRenderManager().getViewport().getWorldHeight();
        TransformComponent t = controlled.get(TransformComponent.class);
        if (t != null) {
            t.position.x = MathUtils.clamp(t.position.x, 15f, w - 15f);
            t.position.y = MathUtils.clamp(t.position.y, 15f, h - 15f);
        }

        engine.getRenderManager().setOverlayText(helpText()
                + "\nCollected: " + collected
                + " | Entities: " + engine.getEntityManager().getEntities().size());
    }

    @Override
    public void render() { }

    private void onCollision(CollisionEvent evt) {
        // If controlled overlaps collectible -> remove collectible and increment (demo-only)
        if (evt == null) return;
        Entity a = evt.a, b = evt.b;

        if (isControlled(a) && isCollectible(b)) {
            b.setActive(false);
            collected++;
        } else if (isControlled(b) && isCollectible(a)) {
            a.setActive(false);
            collected++;
        }
    }

    private boolean isControlled(Entity e) { return e != null && e.hasTag("controlled"); }
    private boolean isCollectible(Entity e) { return e != null && e.hasTag("collectible"); }

    private void spawnCollectibles(int count) {
        float w = engine.getRenderManager().getViewport().getWorldWidth();
        float h = engine.getRenderManager().getViewport().getWorldHeight();
        for (int i = 0; i < count; i++) {
            float x = MathUtils.random(20f, w - 20f);
            float y = MathUtils.random(20f, h - 20f);
            DemoFactory.createCollectible(engine, x, y, 8f, new Color(1f, 0.9f, 0.2f, 1f));
        }
    }

    private String helpText() {
        return ""
            + "Arcade Demo Scene (theme only)\n"
            + "Arrow Keys: move | [SPACE] spawn +25 | [R] reset | [ESC] menu";
    }
}
