package com.inf1009.demo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.inf1009.engine.Engine;
import com.inf1009.engine.collision.CollisionManager;
import com.inf1009.engine.scene.AbstractScene;

/**
 * Stress Test Scene
 *
 * Showcases scalability and performance:
 * - Spawns many generic entities
 * - Movement + collisions managed by the engine
 * - Displays broadphase pair checks vs collisions per frame
 */
public class StressTestScene extends AbstractScene {
    private int targetCount = 400;

    public StressTestScene(Engine engine) {
        super(engine);
    }

    @Override
    public void onEnter() {
        engine.getEntityManager().removeAll();
        spawn(targetCount);
        engine.getRenderManager().setOverlayText(helpText());
    }

    @Override
    public void update(float delta) {
        // Demo-only controls (raw keys are fine for demo layer)
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) setCount(100);
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) setCount(400);
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)) setCount(1000);
        if (Gdx.input.isKeyJustPressed(Input.Keys.R)) setCount(targetCount);
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            engine.getSceneManager().setScene(new MenuScene(engine));
            return;
        }

        CollisionManager cm = engine.getCollisionManager();
        engine.getRenderManager().setOverlayText(
                helpText()
                        + "\nEntities: " + engine.getEntityManager().getEntities().size()
                        + " | Candidate pairs: " + cm.getLastFramePairsTested()
                        + " | Collisions: " + cm.getLastFrameCollisions()
        );
    }

    @Override
    public void render() {
        // Rendering handled by RenderManager
    }

    private void setCount(int count) {
        targetCount = count;
        engine.getEntityManager().removeAll();
        spawn(targetCount);
    }

    private void spawn(int count) {
        float w = engine.getRenderManager().getViewport().getWorldWidth();
        float h = engine.getRenderManager().getViewport().getWorldHeight();

        for (int i = 0; i < count; i++) {
            float x = MathUtils.random(30f, w - 30f);
            float y = MathUtils.random(30f, h - 30f);
            float r = MathUtils.random(5f, 10f);
            Color c = new Color(MathUtils.random(), MathUtils.random(), MathUtils.random(), 1f);
            DemoFactory.createMovingCircle(engine, x, y, r, c);
        }
    }

    private String helpText() {
        return "Stress Test Scene\n"
                + "[1]=100 | [2]=400 | [3]=1000 entities | [R] respawn | [ESC] menu";
    }
}
