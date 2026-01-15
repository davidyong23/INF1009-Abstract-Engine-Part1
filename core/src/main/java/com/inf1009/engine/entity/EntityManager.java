package com.inf1009.engine.entity;

import com.inf1009.engine.Engine;
import com.inf1009.engine.IManager;

import java.util.*;
import java.util.function.Predicate;

/** Must-have: Entity management (create/manage/update lifecycle). */
public class EntityManager implements IManager {
    private final Engine engine;
    private final List<Entity> entities = new ArrayList<>();
    private final List<Entity> toAdd = new ArrayList<>();
    private final List<Entity> toRemove = new ArrayList<>();

    public EntityManager(Engine engine) {
        this.engine = engine;
    }

    /** Exposes engine reference for integrations/tests; keeps managers loosely coupled. */
    public Engine getEngine() {
        return engine;
    }


    public Entity createEntity() {
        Entity e = new Entity();
        addEntity(e);
        return e;
    }

    public void addEntity(Entity e) {
        if (e != null) toAdd.add(e);
    }

    public void removeEntity(Entity e) {
        if (e != null) toRemove.add(e);
    }

    public void removeAll() {
        toRemove.addAll(entities);
    }

    public List<Entity> getEntities() {
        return Collections.unmodifiableList(entities);
    }

    public List<Entity> find(Predicate<Entity> predicate) {
        List<Entity> result = new ArrayList<>();
        for (Entity e : entities) {
            if (e.isActive() && predicate.test(e)) result.add(e);
        }
        return result;
    }

    @Override
    public void update(float delta) {
        // No entity-specific update here (keeps engine generic).
        // Managers handle behaviour based on components.

        // Apply pending adds/removes safely.
        if (!toAdd.isEmpty()) {
            entities.addAll(toAdd);
            toAdd.clear();
        }
        if (!toRemove.isEmpty()) {
            entities.removeAll(toRemove);
            toRemove.clear();
        }
        // Cleanup inactive
        entities.removeIf(e -> !e.isActive());
    }

    @Override public void render() { /* rendering handled by RenderManager */ }
    @Override public void resize(int width, int height) { }
    @Override public void dispose() { entities.clear(); toAdd.clear(); toRemove.clear(); }
}