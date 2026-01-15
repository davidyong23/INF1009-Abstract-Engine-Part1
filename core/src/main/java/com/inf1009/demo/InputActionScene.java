package com.inf1009.demo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.inf1009.engine.Engine;
import com.inf1009.engine.EventBus;
import com.inf1009.engine.component.MovementComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;
import com.inf1009.engine.io.Action;
import com.inf1009.engine.io.ActionEvent;
import com.inf1009.engine.scene.AbstractScene;

/**
 * Input/Output demo that uses the engine's InputManager mapping (ActionEvent)
 * instead of hard-coding keys in the scene.
 */
public class InputActionScene extends AbstractScene {
    private Entity controlled;
    private boolean up, down, left, right;
    private EventBus.Subscription sub;

    public InputActionScene(Engine engine) {
        super(engine);
    }

    @Override
    public void onEnter() {
        engine.getEntityManager().removeAll();
        float w = engine.getRenderManager().getViewport().getWorldWidth();
        float h = engine.getRenderManager().getViewport().getWorldHeight();

        controlled = DemoFactory.createControlledEntity(engine, w / 2f, h / 2f, 24f,
                new Color(0.25f, 0.85f, 0.95f, 1f));

        // Add some obstacles (triggers) to show collision events without physics resolution.
        for (int i = 0; i < 8; i++) {
            float x = MathUtils.random(50f, w - 50f);
            float y = MathUtils.random(50f, h - 50f);
            DemoFactory.createStaticRectTrigger(engine, x, y, 28f, 28f,
                    new Color(1f, 0.55f, 0.35f, 1f));
        }

        // Subscribe to abstract actions coming from InputManager
        sub = engine.getEventBus().subscribeHandle(ActionEvent.class, this::onAction);

        engine.getRenderManager().setOverlayText(helpText());
    }

    @Override
    public void onExit() {
        if (sub != null) sub.unsubscribe();
        sub = null;
    }

    @Override
    public void update(float delta) {
        // Optional raw key for menu (demo layer)
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            engine.getSceneManager().setScene(new MenuScene(engine));
            return;
        }

        MovementComponent m = controlled.get(MovementComponent.class);
        if (m != null) {
            float speed = 240f;
            float vx = 0, vy = 0;
            if (up) vy += speed;
            if (down) vy -= speed;
            if (left) vx -= speed;
            if (right) vx += speed;
            m.velocity.set(vx, vy);
        }

        // Keep inside bounds (demo-only)
        float w = engine.getRenderManager().getViewport().getWorldWidth();
        float h = engine.getRenderManager().getViewport().getWorldHeight();
        TransformComponent t = controlled.get(TransformComponent.class);
        if (t != null) {
            t.position.x = MathUtils.clamp(t.position.x, 15f, w - 15f);
            t.position.y = MathUtils.clamp(t.position.y, 15f, h - 15f);
        }

        engine.getRenderManager().setOverlayText(helpText()
                + "\nEntities: " + engine.getEntityManager().getEntities().size());
    }

    @Override
    public void render() {
        // Rendering handled by RenderManager
    }

    private void onAction(ActionEvent evt) {
        if (evt == null) return;
        if (evt.action == Action.UP) up = evt.pressed;
        if (evt.action == Action.DOWN) down = evt.pressed;
        if (evt.action == Action.LEFT) left = evt.pressed;
        if (evt.action == Action.RIGHT) right = evt.pressed;
    }

    private String helpText() {
        return "Input Action Scene\n"
                + "Uses engine InputManager -> ActionEvent mapping\n"
                + "Arrow keys move | [ESC] menu";
    }
}
