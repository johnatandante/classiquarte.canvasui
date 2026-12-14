package ts.volta.it.classiquarte.canvasui.controller;

import java.awt.event.*;

import ts.volta.it.classiquarte.canvasui.model.bean.Circle;
import ts.volta.it.classiquarte.canvasui.model.business.CustomPainter;


public class CanvasMouseMoveListener implements MouseMotionListener {

    private final CustomPainter painter;
    
    public CanvasMouseMoveListener(CustomPainter painter) {
        this.painter = painter;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        Circle c = new Circle(e.getX(), e.getY());
        painter.addItem(c);
        painter.update();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        return;
    }

}
