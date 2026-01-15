package com.inf1009.engine.io;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.inf1009.engine.Engine;
import com.inf1009.engine.IManager;

/** Must-have: Input management (maps raw input to generic actions). */
public class InputManager implements IManager {
    private final Engine engine;

    public InputManager(Engine engine) {
        this.engine = engine;
    }

    @Override
    public void update(float delta) {
        // Publish action events (pressed state) each frame.
        publish(Action.UP, Gdx.input.isKeyPressed(Input.Keys.UP));
        publish(Action.DOWN, Gdx.input.isKeyPressed(Input.Keys.DOWN));
        publish(Action.LEFT, Gdx.input.isKeyPressed(Input.Keys.LEFT));
        publish(Action.RIGHT, Gdx.input.isKeyPressed(Input.Keys.RIGHT));

        publish(Action.PRIMARY, Gdx.input.isKeyJustPressed(Input.Keys.SPACE));
        publish(Action.SECONDARY, Gdx.input.isKeyJustPressed(Input.Keys.C));

        publish(Action.CONFIRM, Gdx.input.isKeyJustPressed(Input.Keys.ENTER));
        publish(Action.CANCEL, Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE));

        publish(Action.NEXT, Gdx.input.isKeyJustPressed(Input.Keys.TAB));
        publish(Action.PREVIOUS, Gdx.input.isKeyJustPressed(Input.Keys.SHIFT_LEFT));
    }

    private void publish(Action a, boolean pressed) {
        engine.getEventBus().publish(new ActionEvent(a, pressed));
    }

    @Override public void render() { }
    @Override public void resize(int width, int height) { }
    @Override public void dispose() { }
}
