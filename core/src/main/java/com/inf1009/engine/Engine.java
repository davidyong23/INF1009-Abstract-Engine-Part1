package com.inf1009.engine;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.inf1009.engine.scene.SceneManager;
import com.inf1009.engine.entity.EntityManager;
import com.inf1009.engine.movement.MovementManager;
import com.inf1009.engine.collision.CollisionManager;
import com.inf1009.engine.io.InputManager;
import com.inf1009.engine.io.RenderManager;

import java.util.ArrayList;
import java.util.List;

/**
 * The Abstract Engine (Part 1): generic foundation that is NOT tied to any specific simulation.
 * It wires up the must-have managers and runs the update/render lifecycle.
 */
public class Engine {
    private final EngineConfig config;
    private final EventBus eventBus = new EventBus();

    private final SceneManager sceneManager;
    private final EntityManager entityManager;
    private final MovementManager movementManager;
    private final CollisionManager collisionManager;
    private final InputManager inputManager;
    private final RenderManager renderManager;

    private final List<IManager> managers = new ArrayList<>();

    public Engine(EngineConfig config) {
        this.config = config;

        sceneManager = new SceneManager(this);
        entityManager = new EntityManager(this);
        movementManager = new MovementManager(this);
        collisionManager = new CollisionManager(this);
        inputManager = new InputManager(this);
        renderManager = new RenderManager(this);

        // Order matters: input -> scene -> movement -> collision -> entity maintenance -> render
        managers.add(inputManager);
        managers.add(sceneManager);
        managers.add(movementManager);
        managers.add(collisionManager);
        managers.add(entityManager);
        managers.add(renderManager);
    }

    public EngineConfig getConfig() { return config; }
    public EventBus getEventBus() { return eventBus; }

    public SceneManager getSceneManager() { return sceneManager; }
    public EntityManager getEntityManager() { return entityManager; }
    public MovementManager getMovementManager() { return movementManager; }
    public CollisionManager getCollisionManager() { return collisionManager; }
    public InputManager getInputManager() { return inputManager; }
    public RenderManager getRenderManager() { return renderManager; }

    public void update(float delta) {
        for (IManager m : managers) m.update(delta);
    }

    public void render() {
        Gdx.gl.glClearColor(config.clearR, config.clearG, config.clearB, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        for (IManager m : managers) m.render();
    }

    public void resize(int width, int height) {
        for (IManager m : managers) m.resize(width, height);
    }

    public void dispose() {
        for (int i = managers.size() - 1; i >= 0; i--) managers.get(i).dispose();
        eventBus.clearAll();
    }
}
