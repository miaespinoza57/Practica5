//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.Polygon;
import java.awt.Shape;
import java.awt.geom.Path2D;

public class Triangle {
    private int height;
    private int width;
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;
    private int x;
    private int y;
    private int size = 40;

    public Triangle() {
        this.height = 60;
        this.width = 70;
        this.xPosition = 210;
        this.yPosition = 140;
        this.color = "green";
        this.isVisible = false;
    }

    public Triangle(double x, double y) {
        this.x = (int)x;
        this.y = (int)y;
    }

    public Shape getShape() {
        Path2D triangle = new Path2D.Double();
        triangle.moveTo((double)this.x, (double)this.y);
        triangle.lineTo((double)(this.x + this.size), (double)(this.y + this.size));
        triangle.lineTo((double)(this.x - this.size), (double)(this.y + this.size));
        triangle.closePath();
        return triangle;
    }

    public void makeVisible() {
        this.isVisible = true;
        this.draw();
    }

    public void makeInvisible() {
        this.erase();
        this.isVisible = false;
    }

    public void moveRight() {
        this.moveHorizontal(20);
    }

    public void moveLeft() {
        this.moveHorizontal(-20);
    }

    public void moveUp() {
        this.moveVertical(-20);
    }

    public void moveDown() {
        this.moveVertical(20);
    }

    public void moveHorizontal(int distance) {
        this.erase();
        this.xPosition += distance;
        this.draw();
    }

    public void moveVertical(int distance) {
        this.erase();
        this.yPosition += distance;
        this.draw();
    }

    public void slowMoveHorizontal(int distance) {
        int delta;
        if (distance < 0) {
            delta = -1;
            distance = -distance;
        } else {
            delta = 1;
        }

        for(int i = 0; i < distance; ++i) {
            this.xPosition += delta;
            this.draw();
        }

    }

    public void slowMoveVertical(int distance) {
        int delta;
        if (distance < 0) {
            delta = -1;
            distance = -distance;
        } else {
            delta = 1;
        }

        for(int i = 0; i < distance; ++i) {
            this.yPosition += delta;
            this.draw();
        }

    }

    public void changeSize(int newHeight, int newWidth) {
        this.erase();
        this.height = newHeight;
        this.width = newWidth;
        this.draw();
    }

    public void changeColor(String newColor) {
        this.color = newColor;
        this.draw();
    }

    private void draw() {
        if (this.isVisible) {
            Canvas canvas = Canvas.getCanvas();
            int[] xpoints = new int[]{this.xPosition, this.xPosition + this.width / 2, this.xPosition - this.width / 2};
            int[] ypoints = new int[]{this.yPosition, this.yPosition + this.height, this.yPosition + this.height};
            canvas.draw(this, this.color, new Polygon(xpoints, ypoints, 3));
            canvas.wait(10);
        }

    }

    private void erase() {
        if (this.isVisible) {
            Canvas canvas = Canvas.getCanvas();
            canvas.erase(this);
        }

    }
}
