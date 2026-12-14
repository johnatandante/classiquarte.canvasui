package ts.volta.it.classiquarte.canvasui;

import java.awt.EventQueue;
import javax.swing.JFrame;

import ts.volta.it.classiquarte.canvasui.view.CanvasFrame;

public class CanvasExample {

  // main method
  public static void main(String args[]) {

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JFrame frame = new CanvasFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
  }

}
