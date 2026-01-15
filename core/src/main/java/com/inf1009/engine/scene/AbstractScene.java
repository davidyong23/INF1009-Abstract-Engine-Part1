package com.inf1009.engine.scene;

import com.inf1009.engine.Engine;

/** Convenience base class. Keeps engine reference in the demo layer (not global singletons). */
public abstract class AbstractScene implements IScene {
    protected final Engine engine;

    protected AbstractScene(Engine engine) {
        this.engine = engine;
    }

    @Override public void onEnter() {}
    @Override public void onExit() {}
    @Override public void resize(int width, int height) {}
    @Override public void dispose() {}
}
