package com.kourae.camera3d;
import static org.lwjgl.opengl.GL11.*;
public class Camera {
    private float x, y, z;
    private float pitch, yaw;
    public Camera(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.pitch = 0;
        this.yaw = 0;
    }
    public void moveForward(float distance) {
        x += distance * Math.sin(Math.toRadians(yaw));
        z -= distance * Math.cos(Math.toRadians(yaw));
    }
    public void moveBackward(float distance) {
        x -= distance * Math.sin(Math.toRadians(yaw));
        z += distance * Math.cos(Math.toRadians(yaw));
    }
    public void strafeLeft(float distance) {
        x -= distance * Math.cos(Math.toRadians(yaw));
        z -= distance * Math.sin(Math.toRadians(yaw));
    }
    public void strafeRight(float distance) {
        x += distance * Math.cos(Math.toRadians(yaw));
        z += distance * Math.sin(Math.toRadians(yaw));
    }

    public void moveUp(float distance) {
        y += distance;
    }

    public void moveDown(float distance) {
        y -= distance;
        if (y < 1.6f) y = 1.6f; // Para no hundirse
    }
    public void rotate(float pitchDelta, float yawDelta) {
        pitch += pitchDelta;
        yaw += yawDelta;
        // Le pongo límite porque si no va a dar marometas a lo pendejo
        if (pitch > 89.0f) pitch = 89.0f;
        if (pitch < -89.0f) pitch = -89.0f;
    }
    public float getX() { return x; }
    public float getY() { return y; }
    public float getZ() { return z; }
    public float getPitch() { return pitch; }
    public float getYaw() { return yaw; }
    
    public void applyView() {
        glRotatef(pitch, 1, 0, 0);
        glRotatef(yaw, 0, 1, 0);
        glTranslatef(-x, -y, -z);
    }
}
