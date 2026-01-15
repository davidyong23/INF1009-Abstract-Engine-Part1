package com.inf1009.engine.scene;

public interface IScene {
    /** called once when scene becomes active */
    void onEnter();

    /** called once when scene stops being active */
    void onExit();

    /** per-frame update */
    void update(float delta);

    /** per-frame render */
    void render();

    /** resize */
    void resize(int width, int height);

    /** cleanup */
    void dispose();
}
