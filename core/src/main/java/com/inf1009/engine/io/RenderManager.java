package com.inf1009.engine.io;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.inf1009.engine.Engine;
import com.inf1009.engine.IManager;
import com.inf1009.engine.component.RenderableComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;

import java.util.List;

/** Must-have: Output management (rendering). */
public class RenderManager implements IManager {
    private final Engine engine;

    private final FitViewport viewport;
    private final ShapeRenderer shapes = new ShapeRenderer();
    private final BitmapFont font = new BitmapFont();

    // Optional overlay text set by demo scenes
    private String overlay = "";

    public RenderManager(Engine engine) {
        this.engine = engine;
        viewport = new FitViewport(engine.getConfig().viewportWidth, engine.getConfig().viewportHeight);
        font.getData().setScale(1.0f);
    }

    public FitViewport getViewport() { return viewport; }

    /** Demo can set overlay text (kept generic). */
    public void setOverlayText(String text) {
        overlay = (text == null) ? "" : text;
    }

    @Override
    public void update(float delta) {
        // nothing
    }

    @Override
    public void render() {
        viewport.apply();
        shapes.setProjectionMatrix(viewport.getCamera().combined);

        List<Entity> renderables = engine.getEntityManager().find(
                e -> e.has(TransformComponent.class) && e.has(RenderableComponent.class)
        );

        shapes.begin(ShapeRenderer.ShapeType.Filled);
        for (Entity e : renderables) {
            TransformComponent t = e.get(TransformComponent.class);
            RenderableComponent r = e.get(RenderableComponent.class);

            shapes.setColor(r.color);
            switch (r.renderShape) {
                case CIRCLE:
                    shapes.circle(t.position.x, t.position.y, r.radius);
                    break;
                case RECT:
                    shapes.rect(t.position.x - r.width/2f, t.position.y - r.height/2f, r.width, r.height);
                    break;
            }
        }
        shapes.end();
        // Simple HUD
        // (HUD rendering is handled in renderText())

        // Use SpriteBatch-less font rendering via ShapeRenderer not supported; create SpriteBatch lazily
        // To keep dependencies minimal, we'll use SpriteBatch here (from gdx core).
        renderText();
    }

    private com.badlogic.gdx.graphics.g2d.SpriteBatch batch;
    private void renderText() {
        if (batch == null) batch = new com.badlogic.gdx.graphics.g2d.SpriteBatch();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();
        if (!overlay.isEmpty()) {
            font.draw(batch, overlay, 10, viewport.getWorldHeight() - 10);
        }
        // FPS bottom-left
        font.draw(batch, "FPS: " + Gdx.graphics.getFramesPerSecond(), 10, 20);
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        shapes.dispose();
        font.dispose();
        if (batch != null) batch.dispose();
    }
}
