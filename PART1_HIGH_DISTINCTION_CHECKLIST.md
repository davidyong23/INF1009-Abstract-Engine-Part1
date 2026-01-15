INF1009 Team Project Part 1 (Abstract Engine) – High Distinction Checklist

This codebase is split into:
- Engine (non-contextual, reusable): com.inf1009.engine.*
- Demo/Simulation (contextual showcase only): com.inf1009.demo.*

Must-haves (Part 1)

1) Scene Management (com.inf1009.engine.scene)
- Load/unload scenes (IScene, AbstractScene)
- Switch scenes safely (SceneManager)
- Demo: MenuScene -> Sandbox/InputAction/StressTest/Interaction demo

2) Entity Management (com.inf1009.engine.entity)
- Entity + Component model (Entity, Component)
- Safe add/remove queues and inactive cleanup (EntityManager)
- Demo: scenes spawn/clear hundreds of entities and reset safely

3) Movement Management (com.inf1009.engine.movement)
- Generic movement integration based on Transform + Movement components
- Supports acceleration, velocity, max speed
- Demo: moving circles / player-controlled entity

4) Collision Management (com.inf1009.engine.collision)
- Generic detection (CollisionDetector) for circle/rect
- Generic resolution (CollisionResolver) for physical separation/bounce
- Broadphase scalability (SpatialHashBroadphase) to reduce pair checks
- Publishes CollisionEvent (EventBus) so demo/logic can react without coupling
- Demo overlay shows candidate pairs vs actual collisions each frame

5) Input/Output Management (com.inf1009.engine.io)
- InputManager maps raw keys to generic actions (Action, ActionEvent)
- RenderManager renders generic shapes (RenderableComponent) + HUD overlay
- Demo: InputActionScene moves entity ONLY via ActionEvent subscription

Additional HD-friendly design points
- EventBus supports unsubscribe handles (EventBus.Subscription) to prevent leaks across scene transitions
- Clear separation of engine vs demo code to avoid context-specific logic inside the engine
- Demonstrates scalability: StressTestScene spawns 100/400/1000 entities while keeping collision checks performant
- Demonstrates extensibility: new scenes can be added without touching engine managers

How to run
- See RUN_IN_ECLIPSE.txt
- Run desktop/DesktopLauncher.java
