package com.inf1009.engine.scene;

import com.inf1009.engine.Engine;
import com.inf1009.engine.IManager;

/** Must-have: Scene management (load/unload/switch). */
public class SceneManager implements IManager {
    private final Engine engine;
    private IScene current;

    public SceneManager(Engine engine) {
        this.engine = engine;
    }

    public IScene getCurrent() { return current; }

    public void setScene(IScene next) {
        if (next == null) return;
        if (current != null) {
            current.onExit();
            current.dispose();
        }
        current = next;
        current.onEnter();
        // ensure scene sees latest size
        current.resize(engine.getConfig().viewportWidth, engine.getConfig().viewportHeight);
    }

    @Override
    public void update(float delta) {
        if (current != null) current.update(delta);
    }

    @Override
    public void render() {
        if (current != null) current.render();
    }

    @Override
    public void resize(int width, int height) {
        if (current != null) current.resize(width, height);
    }

    @Override
    public void dispose() {
        if (current != null) {
            current.onExit();
            current.dispose();
            current = null;
        }
    }
}
