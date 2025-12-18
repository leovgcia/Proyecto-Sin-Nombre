package com.kourae.camera3d;
import org.lwjgl.glfw.GLFWCursorPosCallback;

public final class Mouse extends GLFWCursorPosCallback {

    private double lastX;
    private double lastY;

    private double deltaX;
    private double deltaY;

    private boolean first = true;

    @Override
    public void invoke(long window, double xpos, double ypos) {
        if (first) {
            lastX = xpos;
            lastY = ypos;
            first = false;
            return;
        }

        deltaX = xpos - lastX;
        deltaY = ypos - lastY;

        lastX = xpos;
        lastY = ypos;
    }

    public double dx() {
        return deltaX;
    }

    public double dy() {
        return deltaY;
    }

    public void reset() {
        deltaX = 0;
        deltaY = 0;
    }
}
