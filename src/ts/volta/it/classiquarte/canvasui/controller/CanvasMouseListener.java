package ts.volta.it.classiquarte.canvasui.controller;

import java.awt.event.MouseEvent;

import javax.swing.event.*;

import ts.volta.it.classiquarte.canvasui.model.bean.Circle;
import ts.volta.it.classiquarte.canvasui.model.business.CustomPainter;

import java.awt.event.*;


public class CanvasMouseListener extends MouseInputAdapter {
 
    private final CustomPainter painter;
    MouseMotionListener mouseMoveListener;
    
    public CanvasMouseListener(CustomPainter painter) {
        this.painter = painter;
    }

    @Override
    public void mousePressed(MouseEvent e) {

        mouseMoveListener = new CanvasMouseMoveListener(this.painter);
        e.getComponent().addMouseMotionListener(mouseMoveListener);

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        e.getComponent().removeMouseMotionListener(mouseMoveListener);

        painter.addItem(new Circle(e.getX(), e.getY()));
        painter.update();
        //painter.clearItems();
    
    }

}
