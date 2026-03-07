package io.schupke.threedee;

import io.schupke.threedee.engine.Engine;
import io.schupke.threedee.engine.scene.Scene;
import io.schupke.threedee.engine.window.Window;
import io.schupke.threedee.engine.window.WindowOptions;
import io.schupke.threedee.engine.graph.Render;
import io.schupke.threedee.engine.IAppLogic;

/**
 * Entry point for the threedee LWJGL application.
 */
public final class Main implements IAppLogic {
    public static void main(String[] args) {
        Main main = new Main();
        Engine gameEng = new Engine("Three Dee", new WindowOptions(), main);
        gameEng.start();
    }

    @Override
    public void cleanup() {
        // Nothing to be done yet
    }

    @Override
    public void init(Window window, Scene scene, Render render) {
        // Nothing to be done yet
    }

    @Override
    public void input(Window window, Scene scene, long diffTimeMillis) {
        // Nothing to be done yet
    }

    @Override
    public void update(Window window, Scene scene, long diffTimeMillis) {
        // Nothing to be done yet
    }
}
