package ts.volta.it.classiquarte.canvasui.view;

// importing awt class  
import java.awt.*;  
import java.awt.event.MouseListener;

import ts.volta.it.classiquarte.canvasui.controller.CanvasKeyboardListener;
import ts.volta.it.classiquarte.canvasui.controller.CanvasMouseListener;
import ts.volta.it.classiquarte.canvasui.model.bean.Circle;
import ts.volta.it.classiquarte.canvasui.model.business.CustomPainter;
import ts.volta.it.classiquarte.canvasui.model.business.Picasso;

import java.awt.event.KeyListener;

// class which inherits the Canvas class  
// to create Canvas  
public class MyCanvas extends Canvas {

  public static final Color DEFAULT_COLOR = Color.red;
  public static final int INITIAL_POSITION_X = 75;
  public static final int INITIAL_POSITION_Y = 75;
  public static final int OVAL_SIZE_W = 50;
  public static final int OVAL_SIZE_H = 50;

  private CustomPainter customPainter;
  private Circle movingCircle;

  // class constructor
  public MyCanvas() {

    this.customPainter = new Picasso();

    setBackground(Color.GRAY);
    setSize(300, 200);

    customPainter.setGraphics(this);

    this.movingCircle = new Circle(Color.BLUE);
    customPainter.addItem(movingCircle);

    MouseListener mouseInputListener = new CanvasMouseListener(this.customPainter);
    this.addMouseListener(mouseInputListener);

    KeyListener keyboardListener = new CanvasKeyboardListener(this.movingCircle, this.customPainter);
    this.addKeyListener(keyboardListener);
  }

  public Circle getMovingCircle() {
    return this.movingCircle;
  }

  @Override
  // paint() method to draw inside the canvas
  public void paint(Graphics g) {
    super.paint(g);

    // questo viene invocato una volta sola
    
    // adding specifications
    customPainter.init(this.getWidth(), this.getHeight());
    
  }

  public CustomPainter getPainter() {
    return this.customPainter;
  }

}