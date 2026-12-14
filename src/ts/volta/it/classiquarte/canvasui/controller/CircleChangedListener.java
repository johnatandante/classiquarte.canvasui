package ts.volta.it.classiquarte.canvasui.controller;

import ts.volta.it.classiquarte.canvasui.model.bean.Circle;
import ts.volta.it.classiquarte.canvasui.model.business.CustomPainter;

public class CircleChangedListener implements CircleChangedEvent {

    CustomPainter painter;

    public CircleChangedListener(CustomPainter painter) {
        this.painter = painter;
    }

    @Override
    public void onCircleChanged(Circle circle) {
        //System.out.printf("Circle changed: %s\n", circle.toString());
        //this.painter.addItem(circle);
        this.painter.update();
    }

}
