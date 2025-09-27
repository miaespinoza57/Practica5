//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.Polygon;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;

public class Person {
    private int height;
    private int width;
    private int xPosition;
    private int yPosition;
    private String color;
    private boolean isVisible;
    private int x;
    private int y;
    private int size = 20;

    public Person() {
        this.height = 60;
        this.width = 30;
        this.xPosition = 280;
        this.yPosition = 190;
        this.color = "black";
        this.isVisible = false;
    }

    public Person(double x, double y) {
        this.x = (int)x;
        this.y = (int)y;
    }

    public Shape getShape() {
        return new Ellipse2D.Double((double)this.x, (double)this.y, (double)this.size, (double)this.size);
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
        int bh = (int)((double)this.height * 0.7);
        int hh = (this.height - bh) / 2;
        int hw = this.width / 2;
        int x = this.xPosition;
        int y = this.yPosition;
        if (this.isVisible) {
            Canvas canvas = Canvas.getCanvas();
            int[] xpoints = new int[]{x - 3, x - hw, x - hw, x - (int)((double)hw * 0.2) - 1, x - (int)((double)hw * 0.2) - 1, x - hw, x - hw + (int)((double)hw * 0.4) + 1, x, x + hw - (int)((double)hw * 0.4) - 1, x + hw, x + (int)((double)hw * 0.2) + 1, x + (int)((double)hw * 0.2) + 1, x + hw, x + hw, x + 3, x + (int)((double)hw * 0.6), x + (int)((double)hw * 0.6), x + 3, x - 3, x - (int)((double)hw * 0.6), x - (int)((double)hw * 0.6)};
            int[] ypoints = new int[]{y, y + (int)((double)bh * 0.2), y + (int)((double)bh * 0.4), y + (int)((double)bh * 0.2), y + (int)((double)bh * (double)0.5F), y + bh, y + bh, y + (int)((double)bh * 0.65), y + bh, y + bh, y + (int)((double)bh * (double)0.5F), y + (int)((double)bh * 0.2), y + (int)((double)bh * 0.4), y + (int)((double)bh * 0.2), y, y - hh + 3, y - hh - 3, y - hh - hh, y - hh - hh, y - hh - 3, y - hh + 3};
            canvas.draw(this, this.color, new Polygon(xpoints, ypoints, 21));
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
