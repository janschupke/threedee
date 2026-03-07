package io.schupke.threedee;

/**
 * Entry point for the threedee LWJGL application.
 */
public final class Main {

    private Main() {}

    public static void main(String[] args) {
        System.out.println("LWJGL " + org.lwjgl.Version.getVersion());
        // TODO: init GLFW window and OpenGL context
    }
}
