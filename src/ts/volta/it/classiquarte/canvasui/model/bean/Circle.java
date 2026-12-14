package ts.volta.it.classiquarte.canvasui.model.bean;

import java.awt.Color;

public class Circle {


    public static final Color DEFAULT_COLOR = Color.MAGENTA;
    public static final int OVAL_SIZE_W = 50;
    public static final int INITIAL_POSITION_X = 50;
    public static final int INITIAL_POSITION_Y = 25;

    private int x;
    private int y;

    private int width;

    private Color color;

    public Circle() {
        this.x = Circle.INITIAL_POSITION_X;
        this.y = Circle.INITIAL_POSITION_Y;
        this.width = Circle.OVAL_SIZE_W;
        this.color = DEFAULT_COLOR;
    }

    public Circle(Color color) {
        this();
        this.color = color;
    }

    public Circle(int x, int y) {
        this();
        this.x = x;
        this.y = y;
    }

    public Circle(int x, int y, int width) {
        this(x, y);
        this.width = width;
    }

    public int getX() {
        return x;
    }

    public void setX(int value) { this.x = value; }

    public int getY() {
        return y;
    }

    public void setY(int value) { this.y = value; }
 
    public int getWidth() {
        return width;
    }

    public void setWidth(int value) { this.width = value; }

    public int getCenterX() {
        return getX() - (getWidth() / 2);
    }

    public int getCenterY() {
        return getY() - (getWidth() / 2);
    }

    public Color getColor() {
        return color;
    }

    @Override
    public String toString() {
        return String.format("%s (x: %d, y: %d)", this.color.toString(), this.x, this.y );
    }

}
