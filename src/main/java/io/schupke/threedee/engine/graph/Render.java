package io.schupke.threedee.engine.graph;

import org.lwjgl.opengl.GL;
import io.schupke.threedee.engine.scene.Scene;
import io.schupke.threedee.engine.window.Window;

import static org.lwjgl.opengl.GL11.*;

public class Render {
    public Render() {
        GL.createCapabilities();
    }

    public void cleanup() {
        // Nothing to be done here yet
    }

    public void render(Window window, Scene scene) {
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    }
}
