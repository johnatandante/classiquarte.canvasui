package ts.volta.it.classiquarte.canvasui.model.business;

import java.util.*;

import ts.volta.it.classiquarte.canvasui.controller.CircleChangedEvent;
import ts.volta.it.classiquarte.canvasui.model.bean.Circle;


public class Bouncer extends Thread {

    private static int speed = 12;
    private static int OFFSET = 15; 

    private boolean isRunning = true;

    Circle circle;

    List<CircleChangedEvent> listeners = new ArrayList<>();

    public Bouncer(Circle circle) {
        this.circle = circle;
    }

    @Override
    public void run() {
        int flag = 1;
        int i = 0;
        while(true) {
            
            if(isRunning) {
                i = i + (1 * flag);

                this.circle.setX( this.circle.getX() + (OFFSET * flag ));
                
                if (i >= 10) flag = -1;
                else if (i <= 0) flag = 1;
                System.out.printf("%d - %s\n", i, this.circle.toString());
                for(CircleChangedEvent listener : listeners) {
                    listener.onCircleChanged(this.circle);
                }
            } else {
                
            }

            try {
                Thread.sleep( (int)(1000/speed) );
            } catch(IllegalArgumentException iae) {
                System.out.printf("IllegalArgumentException %s", iae.getMessage());
            } catch(InterruptedException ie) {
                System.out.printf("InterruptedException %s", ie.getMessage());
            }
            
        }

    }

    public synchronized void suspend() {
        this.isRunning = false;
    }

    public synchronized void resume() {
        this.isRunning = true;
    }
    
    public void addCircleChangedListener(CircleChangedEvent listener) {
        this.listeners.add(listener);
    }

    public void removeCircleChangedListener(CircleChangedEvent listener) {
        this.listeners.remove(listener);
    }


}
