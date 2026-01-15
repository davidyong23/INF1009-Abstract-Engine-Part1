package com.inf1009.demo;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.inf1009.engine.Engine;
import com.inf1009.engine.component.MovementComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;
import com.inf1009.engine.scene.AbstractScene;

import java.util.List;

/**
 * Generic sandbox to showcase:
 * - Entity creation/removal
 * - Movement updates
 * - Collision bounce (engine)
 * - Scaling (spawn more)
 */
public class SandboxScene extends AbstractScene {
    private enum Mode { LINEAR, WANDER }
    private Mode mode = Mode.LINEAR;

    public SandboxScene(Engine engine) {
        super(engine);
    }

    @Override
    public void onEnter() {
        engine.getEntityManager().removeAll();

        // Spawn initial set
        spawn(50);

        engine.getRenderManager().setOverlayText(helpText());
    }

    @Override
    public void update(float delta) {
        // Controls (demo-only)
        if (com.badlogic.gdx.Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.SPACE)) {
            spawn(50);
        }
        if (com.badlogic.gdx.Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.C)) {
            engine.getEntityManager().removeAll();
        }
        if (com.badlogic.gdx.Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.M)) {
            mode = (mode == Mode.LINEAR) ? Mode.WANDER : Mode.LINEAR;
        }
        if (com.badlogic.gdx.Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ESCAPE)) {
            engine.getSceneManager().setScene(new MenuScene(engine));
            return;
        }

        // Keep entities inside viewport (demo boundary; engine is generic)
        float w = engine.getRenderManager().getViewport().getWorldWidth();
        float h = engine.getRenderManager().getViewport().getWorldHeight();

        List<Entity> movers = engine.getEntityManager().find(
                e -> e.has(TransformComponent.class) && e.has(MovementComponent.class)
        );

        for (Entity e : movers) {
            TransformComponent t = e.get(TransformComponent.class);
            MovementComponent m = e.get(MovementComponent.class);

            if (mode == Mode.WANDER) {
                // small random acceleration drift (demo-only behaviour)
                m.acceleration.set(MathUtils.random(-40, 40), MathUtils.random(-40, 40));
            } else {
                m.acceleration.set(0, 0);
            }

            // reflect off bounds
            if (t.position.x < 10) { t.position.x = 10; m.velocity.x *= -1; }
            if (t.position.x > w - 10) { t.position.x = w - 10; m.velocity.x *= -1; }
            if (t.position.y < 10) { t.position.y = 10; m.velocity.y *= -1; }
            if (t.position.y > h - 10) { t.position.y = h - 10; m.velocity.y *= -1; }
        }

        engine.getRenderManager().setOverlayText(helpText() + "\nEntities: " + engine.getEntityManager().getEntities().size()
                + " | Mode: " + mode
                + "\nCandidate pairs: " + engine.getCollisionManager().getLastFramePairsTested()
                + " | Collisions: " + engine.getCollisionManager().getLastFrameCollisions());
    }

    @Override
    public void render() { }

    private void spawn(int count) {
        float w = engine.getRenderManager().getViewport().getWorldWidth();
        float h = engine.getRenderManager().getViewport().getWorldHeight();
        for (int i = 0; i < count; i++) {
            float x = MathUtils.random(30f, w - 30f);
            float y = MathUtils.random(30f, h - 30f);
            float r = MathUtils.random(6f, 14f);
            Color c = new Color(MathUtils.random(), MathUtils.random(), MathUtils.random(), 1f);
            DemoFactory.createMovingCircle(engine, x, y, r, c);
        }
    }

    private String helpText() {
        return ""
            + "Sandbox Scene\n"
            + "[SPACE] spawn +50 (scalability) | [C] clear | [M] mode | [ESC] menu";
    }
}
