package com.inf1009.engine;

public interface IManager {
    /** Called once per frame to update internal state. */
    void update(float delta);

    /** Called once per frame to render (if applicable). */
    void render();

    /** Called when the window is resized. */
    void resize(int width, int height);

    /** Called on shutdown. */
    void dispose();
}
