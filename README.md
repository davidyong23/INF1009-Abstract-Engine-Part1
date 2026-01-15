# INF1009 Part 1 – Abstract Engine (Java + libGDX)

This project is a **generic Abstract Engine** (non-contextual) with a **demo simulation** to showcase the required managers:
- Scene Management
- Entity Management
- Movement Management
- Collision Management
- Input/Output Management

## Quick run (Desktop)
### Option A (Recommended): use Gradle Wrapper from your IDE
If your IDE generates/uses a Gradle wrapper automatically, you can run:
- `runDesktop` (Gradle task)

### Option B: install Gradle and run
If you have Gradle installed:
```bash
gradle runDesktop
```

> Note: This zip does not include the Gradle wrapper JAR (some environments strip binaries).
> If you need it, run:
```bash
gradle wrapper
```
Then you can use `./gradlew runDesktop`.

## Controls
### Menu Scene
- `1` : Sandbox Scene
- `2` : Arcade Demo Scene

### Sandbox Scene
- `SPACE` : spawn more entities
- `C` : clear entities
- `M` : toggle movement mode (linear / wander)

### Arcade Demo Scene (theme only; engine stays generic)
- Arrow Keys: move controlled entity
- `SPACE` : spawn more collectibles
- `R` : reset scene
- `ESC` : back to menu

## Important
All game/theme-specific behaviour is in `com.inf1009.demo.*`.
The engine is in `com.inf1009.engine.*` and avoids context-specific logic.
