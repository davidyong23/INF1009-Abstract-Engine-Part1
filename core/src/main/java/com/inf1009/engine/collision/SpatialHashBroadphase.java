package com.inf1009.engine.collision;

import com.badlogic.gdx.math.MathUtils;
import com.inf1009.engine.component.ColliderComponent;
import com.inf1009.engine.component.TransformComponent;
import com.inf1009.engine.entity.Entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Simple spatial-hash broadphase to reduce collision pair checks.
 *
 * This is still generic (engine-level) and works for any simulation logic.
 */
public class SpatialHashBroadphase {

    private final float cellSize;

    // cellKey -> list of entities in cell
    private final Map<Long, List<Entity>> grid = new HashMap<>();

    public SpatialHashBroadphase(float cellSize) {
        this.cellSize = Math.max(8f, cellSize);
    }

    public float getCellSize() {
        return cellSize;
    }

    /**
     * Iterate potential pairs using a uniform grid. Each pair is emitted at most once.
     */
    public void forEachPair(List<Entity> entities, PairCallback callback) {
        grid.clear();
        for (Entity e : entities) {
            TransformComponent t = e.get(TransformComponent.class);
            ColliderComponent c = e.get(ColliderComponent.class);
            if (t == null || c == null) continue;

            float r = approxRadius(c);
            int minX = worldToCell(t.position.x - r);
            int maxX = worldToCell(t.position.x + r);
            int minY = worldToCell(t.position.y - r);
            int maxY = worldToCell(t.position.y + r);

            for (int cx = minX; cx <= maxX; cx++) {
                for (int cy = minY; cy <= maxY; cy++) {
                    long key = pack(cx, cy);
                    grid.computeIfAbsent(key, k -> new ArrayList<>()).add(e);
                }
            }
        }

        // De-duplicate pairs: pack entity identity hashcodes into a long.
        Set<Long> seenPairs = new HashSet<>();

        for (Map.Entry<Long, List<Entity>> entry : grid.entrySet()) {
            long cellKey = entry.getKey();
            int cx = unpackX(cellKey);
            int cy = unpackY(cellKey);

            // Check this cell against itself and neighbors (3x3)
            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    long neighborKey = pack(cx + dx, cy + dy);
                    List<Entity> aList = entry.getValue();
                    List<Entity> bList = grid.get(neighborKey);
                    if (bList == null) continue;

                    for (Entity a : aList) {
                        for (Entity b : bList) {
                            if (a == b) continue;

                            int ha = System.identityHashCode(a);
                            int hb = System.identityHashCode(b);
                            int lo = Math.min(ha, hb);
                            int hi = Math.max(ha, hb);
                            long pairKey = (((long) lo) << 32) ^ (hi & 0xffffffffL);

                            if (seenPairs.add(pairKey)) {
                                callback.accept(a, b);
                            }
                        }
                    }
                }
            }
        }
    }

    private int worldToCell(float v) {
        return MathUtils.floor(v / cellSize);
    }

    private long pack(int x, int y) {
        return (((long) x) << 32) ^ (y & 0xffffffffL);
    }

    private int unpackX(long key) {
        return (int) (key >> 32);
    }

    private int unpackY(long key) {
        return (int) key;
    }

    private float approxRadius(ColliderComponent c) {
        switch (c.shape) {
            case RECT:
                return 0.5f * Math.max(c.width, c.height);
            case CIRCLE:
            default:
                return c.radius;
        }
    }
}
