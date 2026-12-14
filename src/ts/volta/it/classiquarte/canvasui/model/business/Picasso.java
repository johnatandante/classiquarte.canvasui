package ts.volta.it.classiquarte.canvasui.model.business;

import java.awt.Canvas;
import java.awt.Graphics;
import java.util.*;

import ts.volta.it.classiquarte.canvasui.model.bean.Circle;

public class Picasso implements CustomPainter {

    Canvas canvas = null;
    List<Circle> circles = new ArrayList<>();

    public Picasso() {

    }

    public void addItem(Circle circle) {
        this.circles.add(circle);
    }

    public void removeItem(Object circle) {
        this.circles.remove(circle);
    }

    public void paint() {
        if(this.canvas == null || canvas.getGraphics() == null) return;
        
        Graphics g = canvas.getGraphics();//.create();
        
        int ics     = this.circles.stream().filter(c -> c != null)
            .map(i -> i.getX())            .reduce(0, Integer::min);
        int ips = this.circles.stream().filter(c -> c != null)
            .map(i -> i.getY())         .reduce(0, Integer::min);
        
        int icsm     = this.circles.stream().filter(c -> c != null)
            .map(i -> i.getX())            .reduce(0, Integer::max);
        int ipsm = this.circles.stream().filter(c -> c != null)
            .map(i -> i.getY())         .reduce(0, Integer::max);

        int w       = this.circles.stream().filter(c -> c != null)
           .map(i -> i.getWidth())     .reduce(0, Integer::max) ;
        //int h       = this.circles.stream().filter(c -> c != null)
        //    .map(i -> i.getHeight())    .reduce(0, Integer::max);
        
        g.clearRect(ics, ips,
             w + icsm,
             w + ipsm);

        for (int i = 0; i < circles.size(); i++) {
            doPaint(this.circles.get(i), g);
        }

    }

    private void doPaint(Circle c, Graphics g) {
        g.setColor(c.getColor());
        g.fillOval(c.getCenterX(), c.getCenterY(), c.getWidth(), c.getWidth());
    }

    public void setGraphics(Canvas g) {
        this.canvas = g;
    }

    public void init(int width, int height) {
        if(canvas == null) return;
        canvas.getGraphics().clearRect(0, 0, width, height);
        this.paint();
    }

    @Override
    public void update() {
        paint();
    }

    @Override
    public void clearItems() {
        this.circles.clear();
        
    }

}
