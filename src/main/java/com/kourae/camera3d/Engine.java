package com.kourae.camera3d;
import static org.lwjgl.glfw.GLFW.*;
public class Engine {
    private Window window;
    private Keyboard keyboard;
    private Mouse mouse;
    private Camera camera;
    private Render render;
    public void run() {
        init();
        loop();
        cleanup();
    }
    private void init() {
        window = new Window();
        window.init();
        keyboard = new Keyboard(window.getHandle());
        mouse = new Mouse();
        camera = new Camera(0, 1.6f, 5);
        render = new Render(camera);
        glfwSetCursorPosCallback(window.getHandle(), mouse);
        glfwSetInputMode(window.getHandle(), GLFW_CURSOR, GLFW_CURSOR_DISABLED);
    }
    private void loop() {
        while (!window.shouldClose()) {
            update();
            render.render();
            window.update();
        }
    }
    private void update() {
        if (keyboard.esc()) {
            System.out.println("ESC presionado - Cerrando...");
            glfwSetWindowShouldClose(window.getHandle(), true);
        }
        float speed = 0.05f;
        if (keyboard.w()) {
            camera.moveForward(speed);
            System.out.println("W - Adelante | Pos: (" + camera.getX() + ", " + camera.getY() + ", " + camera.getZ() + ")");
        }
        if (keyboard.s()) {
            camera.moveBackward(speed);
            System.out.println("S - Atrás | Pos: (" + camera.getX() + ", " + camera.getY() + ", " + camera.getZ() + ")");
        }
        if (keyboard.a()) {
            camera.strafeLeft(speed);
            System.out.println("A - Izquierda | Pos: (" + camera.getX() + ", " + camera.getY() + ", " + camera.getZ() + ")");
        }
        if (keyboard.d()) {
            camera.strafeRight(speed);
            System.out.println("D - Derecha | Pos: (" + camera.getX() + ", " + camera.getY() + ", " + camera.getZ() + ")");
        }
        if (keyboard.q()) {
            camera.moveUp(speed);
            System.out.println("Q - Subir | Pos: (" + camera.getX() + ", " + camera.getY() + ", " + camera.getZ() + ")");
        }
        if (keyboard.e()) {
            camera.moveDown(speed);
            System.out.println("E - Bajar | Pos: (" + camera.getX() + ", " + camera.getY() + ", " + camera.getZ() + ")");
        }
        if (mouse.dx() != 0 || mouse.dy() != 0) {
            camera.rotate(
                (float) -mouse.dy() * 0.1f,
                (float) -mouse.dx() * 0.1f
            );
            System.out.printf("Mouse - Pitch: %.2f°, Yaw: %.2f°%n", camera.getPitch(), camera.getYaw());
        }
        mouse.reset();
    }
    private void cleanup() {
        window.cleanup();
    }
}
