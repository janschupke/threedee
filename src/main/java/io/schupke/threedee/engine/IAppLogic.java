package io.schupke.threedee.engine;

import io.schupke.threedee.engine.graph.Render;
import io.schupke.threedee.engine.scene.Scene;
import io.schupke.threedee.engine.window.Window;

public interface IAppLogic {
    void cleanup();
    void init(Window window, Scene scene, Render render);
    void input(Window window, Scene scene, long diffTimeMillis);
    void update(Window window, Scene scene, long diffTimeMillis);
}
