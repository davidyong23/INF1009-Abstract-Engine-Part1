package com.inf1009.core;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.inf1009.engine.Engine;
import com.inf1009.engine.EngineConfig;
import com.inf1009.demo.MenuScene;

public class MainGame extends Game {
    private Engine engine;

    @Override
    public void create() {
        EngineConfig config = new EngineConfig();
        config.viewportWidth = 960;
        config.viewportHeight = 540;
        config.clearR = 0.08f;
        config.clearG = 0.08f;
        config.clearB = 0.10f;

        engine = new Engine(config);
        engine.getSceneManager().setScene(new MenuScene(engine));
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        engine.update(delta);
        engine.render();
    }

    @Override
    public void resize(int width, int height) {
        engine.resize(width, height);
    }

    @Override
    public void dispose() {
        engine.dispose();
    }
}
