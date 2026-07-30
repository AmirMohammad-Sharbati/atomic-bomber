package view.animations;

import javafx.animation.Transition;
import javafx.util.Duration;
import model.Game;
import model.Tank;

public class TankAnimation extends Transition {
    private Game game;
    private Tank tank;
    private double speed;

    public TankAnimation(Game game, Tank tank, double speed) {
        this.game = game;
        this.tank = tank;
        this.speed = speed;
        this.setCycleCount(INDEFINITE);
        this.setCycleDuration(Duration.millis(100));
    }

    @Override
    protected void interpolate(double frac) {
        double x = tank.getX() + speed;
        if (x < 5 || x > game.getWIDTH() - tank.getWidth() - 5) {
            speed = -speed;
            tank.setScaleX(speed < 0 ? -1 : 1); // The tank image reflects when changing direction.
            x = tank.getX();
        }
        tank.setX(x);
    }
}
