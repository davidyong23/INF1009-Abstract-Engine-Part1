package com.inf1009.engine;

import java.util.*;
import java.util.function.Consumer;

/**
 * Lightweight event bus (innovation) used to keep engine managers decoupled from demo logic.
 * Managers can publish events; the demo layer can subscribe and decide what to do.
 */
public class EventBus {
    private final Map<Class<?>, List<Consumer<?>>> handlers = new HashMap<>();

    /** Small handle so callers can unsubscribe (prevents leaks across scenes). */
    public interface Subscription {
        void unsubscribe();
    }

    /** Subscribe and receive a handle for later unsubscription. */
    public <T> Subscription subscribeHandle(Class<T> type, Consumer<T> handler) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(handler, "handler");
        List<Consumer<?>> list = handlers.computeIfAbsent(type, k -> new ArrayList<>());
        list.add(handler);
        return () -> {
            List<Consumer<?>> current = handlers.get(type);
            if (current != null) {
                current.remove(handler);
                if (current.isEmpty()) handlers.remove(type);
            }
        };
    }

    /** Backwards-compatible subscribe when you don't need to unsubscribe. */
    public <T> void subscribe(Class<T> type, Consumer<T> handler) {
        subscribeHandle(type, handler);
    }

    public <T> void publish(T event) {
        if (event == null) return;
        List<Consumer<?>> list = handlers.get(event.getClass());
        if (list == null) return;
        for (Consumer<?> raw : list) {
            @SuppressWarnings("unchecked")
            Consumer<T> h = (Consumer<T>) raw;
            h.accept(event);
        }
    }

    public void clearAll() {
        handlers.clear();
    }
}
