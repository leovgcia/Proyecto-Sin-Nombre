package com.kourae.camera3d;
import static org.lwjgl.glfw.GLFW.*;
public final class Keyboard {
    private final long window;
    public Keyboard(long window) {this.window = window;}
    public boolean isDown(int key) {return glfwGetKey(window, key) == GLFW_PRESS;}
    public boolean isUp(int key) {return glfwGetKey(window, key) == GLFW_RELEASE;}
    public boolean w() { 
        return isDown(GLFW_KEY_W); 
    }
    public boolean a() { return isDown(GLFW_KEY_A); }
    public boolean s() { return isDown(GLFW_KEY_S); }
    public boolean d() { return isDown(GLFW_KEY_D); }
    public boolean space() { return isDown(GLFW_KEY_SPACE); }
    public boolean shift() { return isDown(GLFW_KEY_LEFT_SHIFT); }
    public boolean esc() {
        return isDown(GLFW_KEY_ESCAPE); 
    }
}