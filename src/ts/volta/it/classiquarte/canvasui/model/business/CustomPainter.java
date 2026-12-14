package ts.volta.it.classiquarte.canvasui.model.business;

import java.awt.Canvas;

import ts.volta.it.classiquarte.canvasui.model.bean.Circle;

public interface CustomPainter {
    
    void paint();
    
    void update();

    void addItem(Circle circle);

    void removeItem(Object circle);

    void init(int width, int height);

    void setGraphics(Canvas g);

    void clearItems();

}
