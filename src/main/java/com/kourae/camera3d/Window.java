package com.kourae.camera3d;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import org.lwjgl.opengl.GL;
public class Window {
    private long window;
    private int width = 500;
    private int height = 500;
    public long getHandle() {
        return window;
    }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void init() {
        if (!glfwInit()) {
            throw new IllegalStateException("No se pudo inicializar GLFW");
        }
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        window = glfwCreateWindow(width, height, "Camera3D", 0, 0);
        if (window == 0) {
            throw new RuntimeException("No se pudo crear la ventana");
        }
        glfwMakeContextCurrent(window);
        GL.createCapabilities();
        glEnable(GL_DEPTH_TEST);
        glMatrixMode(GL_PROJECTION);
        glLoadIdentity();
        float fov = 70.0f;
        float aspect = (float) width / (float) height;
        float zNear = 0.1f;
        float zFar = 100.0f;
        float fH = (float) (Math.tan(fov / 360.0 * Math.PI) * zNear);
        float fW = fH * aspect;
        glFrustum(-fW, fW, -fH, fH, zNear, zFar);        
        glMatrixMode(GL_MODELVIEW);
        glfwShowWindow(window);
    }
    public void update() {
        glfwSwapBuffers(window);
        glfwPollEvents();
    }
    public boolean shouldClose() {
        return glfwWindowShouldClose(window);
    }
    public void cleanup() {
        glfwDestroyWindow(window);
        glfwTerminate();
    }
}
