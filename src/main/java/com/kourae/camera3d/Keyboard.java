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
    //q será para subir
    public boolean q() { 
        return isDown(GLFW_KEY_Q); 
    }
    // e será para bajar
    public boolean e() { 
        return isDown(GLFW_KEY_E); 
    }
    public boolean esc() {
        return isDown(GLFW_KEY_ESCAPE); 
    }
}