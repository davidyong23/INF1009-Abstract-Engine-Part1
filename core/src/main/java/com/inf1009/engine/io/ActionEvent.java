package com.inf1009.engine.io;

public class ActionEvent {
    public final Action action;
    public final boolean pressed;

    public ActionEvent(Action action, boolean pressed) {
        this.action = action;
        this.pressed = pressed;
    }
}
