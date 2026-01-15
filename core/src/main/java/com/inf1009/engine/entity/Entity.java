package com.inf1009.engine.entity;

import java.util.*;

/**
 * Generic entity container. No context-specific logic.
 * Components define behaviour/data; managers operate on components.
 */
public class Entity {
    private final UUID id = UUID.randomUUID();
    private boolean active = true;

    private final Map<Class<? extends Component>, Component> components = new HashMap<>();
    private final Set<String> tags = new HashSet<>();

    public UUID getId() { return id; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public Entity addTag(String tag) { if (tag != null) tags.add(tag); return this; }
    public boolean hasTag(String tag) { return tag != null && tags.contains(tag); }

    public <T extends Component> Entity add(T component) {
        if (component != null) components.put(component.getClass(), component);
        return this;
    }

    public <T extends Component> boolean has(Class<T> type) {
        return type != null && components.containsKey(type);
    }

    public <T extends Component> T get(Class<T> type) {
        Component c = components.get(type);
        if (c == null) return null;
        return type.cast(c);
    }

    public Collection<Component> getAllComponents() { return components.values(); }
}
