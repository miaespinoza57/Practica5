//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.Rectangle2D;

public class Square {
    private int size;
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;
    private int x;
    private int y;

    public Square() {
        this.size = 60;
        this.xPosition = 310;
        this.yPosition = 120;
        this.color = "red";
        this.isVisible = false;
    }

    public Square(double x, double y) {
        this.x = (int)x;
        this.y = (int)y;
    }

    public Shape getShape() {
        return new Rectangle2D.Double((double)this.x, (double)this.y, (double)this.size, (double)this.size);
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

    public void changeSize(int newSize) {
        this.erase();
        this.size = newSize;
        this.draw();
    }

    public void changeColor(String newColor) {
        this.color = newColor;
        this.draw();
    }

    private void draw() {
        if (this.isVisible) {
            Canvas canvas = Canvas.getCanvas();
            canvas.draw(this, this.color, new Rectangle(this.xPosition, this.yPosition, this.size, this.size));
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
