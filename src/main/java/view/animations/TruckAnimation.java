package view.animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import model.Game;
import model.Plane;
import model.Tank;
import model.Truck;

public class TruckAnimation extends Transition {
    private Game game;
    private Plane plane;
    private Pane pane;
    private Truck truck;
    private double speed;

    public TruckAnimation(Game game, Plane plane, Pane pane, Truck truck, double speed) {
        this.game = game;
        this.plane = plane;
        this.pane = pane;
        this.truck = truck;
        this.speed = speed;
        this.setCycleCount(INDEFINITE);
        this.setCycleDuration(Duration.millis(100));
    }

    @Override
    protected void interpolate(double frac) {
        double x = truck.getX() + speed;
        if (x < 5 || x > game.getWIDTH() - truck.getWidth() - 5) {
            speed = -speed;
            truck.setScaleX(speed < 0 ? -1 : 1); // The tank image reflects when changing direction.
            x = truck.getX();
        }
        truck.setX(x);
    }
}
