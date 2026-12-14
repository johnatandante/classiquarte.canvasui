package ts.volta.it.classiquarte.canvasui.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import ts.volta.it.classiquarte.canvasui.model.bean.Circle;
import ts.volta.it.classiquarte.canvasui.model.business.CustomPainter;

public class CanvasKeyboardListener implements KeyListener {
  private static int OFFSET = 10;

  private Circle circle;
  private CustomPainter customPainter;

  public CanvasKeyboardListener(Circle circle, CustomPainter customPainter) {
    this.circle = circle;
    this.customPainter = customPainter;
  }

  @Override
  public void keyPressed(KeyEvent e) {

    switch (e.getKeyCode()) {
      case KeyEvent.VK_LEFT:
        this.circle.setX(this.circle.getX() - OFFSET);
        break;
      case KeyEvent.VK_RIGHT:
        this.circle.setX(this.circle.getX() + OFFSET);
        break;
      case KeyEvent.VK_UP:
        this.circle.setY(this.circle.getY() - OFFSET);
        break;
      case KeyEvent.VK_DOWN:
        this.circle.setY(this.circle.getY() + OFFSET);
        break;
      default:
        return;
    }
    this.customPainter.paint();
  }

  @Override
  public void keyReleased(KeyEvent e) {
    // TODO Auto-generated method stub

  }

  @Override
  public void keyTyped(KeyEvent e) {
    // TODO Auto-generated method stub

  }
}
