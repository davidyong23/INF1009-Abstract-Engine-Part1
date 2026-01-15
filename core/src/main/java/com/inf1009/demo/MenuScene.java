package com.inf1009.demo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.inf1009.engine.Engine;
import com.inf1009.engine.scene.AbstractScene;

public class MenuScene extends AbstractScene {

    public MenuScene(Engine engine) {
        super(engine);
    }

    @Override
    public void onEnter() {
        engine.getEntityManager().removeAll();
        engine.getRenderManager().setOverlayText(menuText());
    }

    @Override
    public void update(float delta) {
        // Keep menu logic in demo layer (contextual).
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) {
            engine.getSceneManager().setScene(new SandboxScene(engine));
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) {
            engine.getSceneManager().setScene(new InputActionScene(engine));
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)) {
            engine.getSceneManager().setScene(new StressTestScene(engine));
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_4)) {
            engine.getSceneManager().setScene(new ArcadeDemoScene(engine));
        }
    }

    @Override
    public void render() {
        // Nothing else; overlay drawn by RenderManager.
    }

    private String menuText() {
        return ""
            + "INF1009 Part 1 - Abstract Engine Demo\n"
            + "----------------------------------\n"
            + "[1] Sandbox Scene (entities + movement + collisions)\n"
            + "[2] Input Action Scene (uses InputManager mapping)\n"
            + "[3] Stress Test Scene (scalability + broadphase stats)\n"
            + "[4] Interaction Demo Scene (theme only, demo layer)\n"
            + "\n"
            + "Tip: Engine code is under com.inf1009.engine.*\n"
            + "Demo code is under com.inf1009.demo.*";
    }
}
