package ts.volta.it.classiquarte.canvasui.model.business;

public class PainterJob extends Thread {
    
    private static int FPS = 30;

    CustomPainter painter;

    public PainterJob(CustomPainter painter) {
        this.painter = painter;
    }

    @Override
    public void run() {

        while(true ) {

            this.painter.paint();
            try {
                Thread.sleep( (int)(1000/FPS));
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

    }
    
}
