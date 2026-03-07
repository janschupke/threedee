package io.schupke.threedee.engine.window;

import io.schupke.threedee.engine.Engine;

public class WindowOptions {
    public WindowOptions() {
        this.compatibleProfile = false;
        this.fps = 30;
        this.height = 600;
        this.ups = 30;
        this.width = 800;
    }

    public boolean compatibleProfile;
    public int fps;
    public int height;
    public int ups = Engine.TARGET_UPS;
    public int width;
}
