package io.schupke.threedee;

import io.schupke.threedee.engine.Engine;
import io.schupke.threedee.engine.scene.Scene;
import io.schupke.threedee.engine.window.Window;
import io.schupke.threedee.engine.window.WindowOptions;
import io.schupke.threedee.engine.graph.Render;
import io.schupke.threedee.engine.IAppLogic;
import io.schupke.threedee.engine.graph.Mesh;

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
        float[] positions = new float[]{
                -0.5f, 0.5f, -1.0f,
                -0.5f, -0.5f, -1.0f,
                0.5f, -0.5f, -1.0f,
                0.5f, 0.5f, -1.0f,
        };
        float[] colors = new float[]{
                0.5f, 0.0f, 0.0f,
                0.0f, 0.5f, 0.0f,
                0.0f, 0.0f, 0.5f,
                0.0f, 0.5f, 0.5f,
        };
        int[] indices = new int[]{
                0, 1, 3, 3, 1, 2,
        };
        Mesh mesh = new Mesh(positions, colors, indices);
        scene.addMesh("quad", mesh);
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
