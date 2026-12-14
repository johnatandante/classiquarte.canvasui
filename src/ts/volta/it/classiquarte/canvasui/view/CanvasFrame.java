package ts.volta.it.classiquarte.canvasui.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.WindowConstants;

import ts.volta.it.classiquarte.canvasui.controller.ButtonBounceListener;
import ts.volta.it.classiquarte.canvasui.controller.CanvasKeyboardListener;
import ts.volta.it.classiquarte.canvasui.controller.CircleChangedEvent;
import ts.volta.it.classiquarte.canvasui.controller.CircleChangedListener;
import ts.volta.it.classiquarte.canvasui.model.business.Bouncer;

import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.ActionListener;


public class CanvasFrame extends JFrame {

    Bouncer repainter;

    public CanvasFrame() {

        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        // creating a frame
        this.setTitle("Canvas Example");

        FlowLayout layout = new FlowLayout();
        this.setLayout(layout);

        // adding canvas to frame
        MyCanvas canvas = new MyCanvas();
        this.add(canvas);

        // setting layout, size and visibility of frame
        this.setSize(400, 400);
        
        JButton b = new JButton("Run/Stop Bounce");
        this.add(b);

        Bouncer bouncer = new Bouncer(canvas.getMovingCircle());
        CircleChangedEvent circleChangedListener = 
            new CircleChangedListener(canvas.getPainter());
        bouncer.addCircleChangedListener(circleChangedListener);

        ActionListener listener = new ButtonBounceListener(bouncer);
        b.addActionListener(listener);

        KeyListener keyboardListener = 
            new CanvasKeyboardListener(canvas.getMovingCircle(), canvas.getPainter());
        this.addKeyListener(keyboardListener);

        this.setFocusable(true);

        // new PainterJob(canvas.getPainter()).start();
    }

}