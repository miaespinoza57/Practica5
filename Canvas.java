//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.image.ImageObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Canvas {
    private static Canvas canvasSingleton;
    private JFrame frame = new JFrame();
    private CanvasPane canvas = new CanvasPane();
    private Graphics2D graphic;
    private Color backgroundColor;
    private Image canvasImage;
    private List<Object> objects;
    private HashMap<Object, ShapeDescription> shapes;

    public static Canvas getCanvas() {
        if (canvasSingleton == null) {
            canvasSingleton = new Canvas("BlueJ Picture Demo", 600, 300, Color.white);
        }

        canvasSingleton.setVisible(true);
        return canvasSingleton;
    }

    private Canvas(String title, int width, int height, Color bgColor) {
        this.frame.setContentPane(this.canvas);
        this.frame.setTitle(title);
        this.frame.setLocation(30, 30);
        this.canvas.setPreferredSize(new Dimension(width, height));
        this.backgroundColor = bgColor;
        this.frame.pack();
        this.objects = new ArrayList();
        this.shapes = new HashMap();
    }

    public void setVisible(boolean visible) {
        if (this.graphic == null) {
            Dimension size = this.canvas.getSize();
            this.canvasImage = this.canvas.createImage(size.width, size.height);
            this.graphic = (Graphics2D)this.canvasImage.getGraphics();
            this.graphic.setColor(this.backgroundColor);
            this.graphic.fillRect(0, 0, size.width, size.height);
            this.graphic.setColor(Color.black);
        }

        this.frame.setVisible(visible);
    }

    public void draw(Object referenceObject, String color, Shape shape) {
        this.objects.remove(referenceObject);
        this.objects.add(referenceObject);
        this.shapes.put(referenceObject, new ShapeDescription(shape, color));
        this.redraw();
    }

    public void erase(Object referenceObject) {
        this.objects.remove(referenceObject);
        this.shapes.remove(referenceObject);
        this.redraw();
    }

    public void drawString(String text, int x, int y, String colorString) {
        this.setForegroundColor(colorString);
        this.graphic.drawString(text, x, y);
        this.canvas.repaint();
    }

    public void setForegroundColor(String colorString) {
        if (colorString.equals("red")) {
            this.graphic.setColor(new Color(235, 25, 25));
        } else if (colorString.equals("black")) {
            this.graphic.setColor(Color.black);
        } else if (colorString.equals("blue")) {
            this.graphic.setColor(new Color(30, 75, 220));
        } else if (colorString.equals("yellow")) {
            this.graphic.setColor(new Color(255, 230, 0));
        } else if (colorString.equals("green")) {
            this.graphic.setColor(new Color(80, 160, 60));
        } else if (colorString.equals("magenta")) {
            this.graphic.setColor(Color.magenta);
        } else if (colorString.equals("white")) {
            this.graphic.setColor(Color.white);
        } else {
            this.graphic.setColor(Color.black);
        }

    }

    public void wait(int milliseconds) {
        try {
            Thread.sleep((long)milliseconds);
        } catch (Exception var3) {
        }

    }

    private void redraw() {
        this.erase();

        for(Object shape : this.objects) {
            ShapeDescription desc = (ShapeDescription)this.shapes.get(shape);
            if (desc != null) {
                desc.draw(this.graphic);
            }
        }

        this.canvas.repaint();
    }

    private void erase() {
        Color original = this.graphic.getColor();
        this.graphic.setColor(this.backgroundColor);
        Dimension size = this.canvas.getSize();
        this.graphic.fill(new Rectangle(0, 0, size.width, size.height));
        this.graphic.setColor(original);
    }

    private class CanvasPane extends JPanel {
        private CanvasPane() {
            Objects.requireNonNull(Canvas.this);
            super();
        }

        public void paint(Graphics g) {
            g.drawImage(Canvas.this.canvasImage, 0, 0, (ImageObserver)null);
        }
    }

    private class ShapeDescription {
        private Shape shape;
        private String colorString;
        private Map<Object, TextDescription> texts;

        public ShapeDescription(Shape shape, String color) {
            Objects.requireNonNull(Canvas.this);
            super();
            this.texts = new HashMap();
            this.shape = shape;
            this.colorString = color;
        }

        public void drawString(Object referenceObject, String text, int x, int y, String color) {
            Canvas.this.objects.remove(referenceObject);
            Canvas.this.objects.add(referenceObject);
            this.texts.put(referenceObject, new TextDescription(text, x, y, color));
            Canvas.this.redraw();
        }

        public void draw(Graphics2D graphic) {
            Canvas.this.setForegroundColor(this.colorString);
            if (this.colorString.equals("outline")) {
                graphic.draw(this.shape);
            } else {
                graphic.fill(this.shape);
            }

        }

        private class TextDescription {
            String text;
            int x;
            int y;
            String color;

            TextDescription(String text, int x, int y, String color) {
                Objects.requireNonNull(ShapeDescription.this);
                super();
                this.text = text;
                this.x = x;
                this.y = y;
                this.color = color;
            }
        }
    }
}
