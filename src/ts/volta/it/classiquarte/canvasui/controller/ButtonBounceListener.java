package ts.volta.it.classiquarte.canvasui.controller;


import java.awt.event.*;

import ts.volta.it.classiquarte.canvasui.model.business.Bouncer;


public class ButtonBounceListener implements ActionListener {
    
    private boolean isFirstRun = true;
    private boolean isRunning = false;

    private Bouncer bouncer;

    public ButtonBounceListener(Bouncer bouncer) {
        this.bouncer = bouncer;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(this.isFirstRun){ 
            this.isFirstRun = !this.isFirstRun;
            bouncer.start();
        }
        else if(isRunning) {
            bouncer.suspend();

        }
        else {
            bouncer.resume();
        }
        isRunning = !isRunning;
    }

}
