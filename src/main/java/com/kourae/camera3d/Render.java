package com.kourae.camera3d;
import static org.lwjgl.opengl.GL11.*;
public class Render {
    private Camera camera;
    public Render(Camera camera) {
        this.camera = camera;
    }
    public void render() {
        glClearColor(0.1f, 0.1f, 0.1f, 1.0f);
        glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
        glLoadIdentity();
        camera.applyView();
        drawGrid();
        drawCubes();
    }
    private void drawGrid() {
        glColor3f(0.3f, 0.3f, 0.3f);
        glBegin(GL_LINES);
        for (int i = -10; i <= 10; i++) {
            glVertex3f(i, 0, -10);
            glVertex3f(i, 0, 10);
            glVertex3f(-10, 0, i);
            glVertex3f(10, 0, i);
        }
        glEnd();
    }
    private void drawCubes() {
        drawCube(0, 0.5f, 0, 1.0f, 1.0f, 0.0f, 0.0f);
    }
    private void drawCube(float x, float y, float z, float size, float r, float g, float b) {
        glPushMatrix();
        glTranslatef(x, y, z);   
        float s = size / 2;
        glColor3f(r, g, b);
        glBegin(GL_QUADS);
        glVertex3f(-s, -s, s);
        glVertex3f(s, -s, s);
        glVertex3f(s, s, s);
        glVertex3f(-s, s, s);
        glVertex3f(-s, -s, -s);
        glVertex3f(-s, s, -s);
        glVertex3f(s, s, -s);
        glVertex3f(s, -s, -s);
        glVertex3f(-s, s, -s);
        glVertex3f(-s, s, s);
        glVertex3f(s, s, s);
        glVertex3f(s, s, -s);
        glVertex3f(-s, -s, -s);
        glVertex3f(s, -s, -s);
        glVertex3f(s, -s, s);
        glVertex3f(-s, -s, s);
        glVertex3f(s, -s, -s);
        glVertex3f(s, s, -s);
        glVertex3f(s, s, s);
        glVertex3f(s, -s, s);
        glVertex3f(-s, -s, -s);
        glVertex3f(-s, -s, s);
        glVertex3f(-s, s, s);
        glVertex3f(-s, s, -s);
        glEnd();
        glPopMatrix();
    }
}
