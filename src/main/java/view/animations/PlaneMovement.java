package view.animations;

import javafx.animation.Transition;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import model.*;
import view.GameLauncher;

public class PlaneMovement extends Transition {
    private Game game;
    private Plane plane;
    private Pane pane;
    private final int duration = 50;
    private double speed = 1;
    private static int angle = 0;

    public PlaneMovement(Game game, Plane plane, Pane pane) {
        this.game = game;
        this.plane = plane;
        this.pane = pane;
        this.setCycleDuration(Duration.millis(duration));
        this.setCycleCount(-1);
    }

    public static int getAngle() {
        return angle % 360;
    }

    public static void setAngle(int angle) {
        PlaneMovement.angle = angle;
    }

    @Override
    protected void interpolate(double frac) {
        double x = (plane.getX() + speed * Math.cos(Math.toRadians(angle))) % game.getWIDTH();
        double y = plane.getY() - speed * Math.sin(Math.toRadians(angle));
        if (x < 0) x = game.getWIDTH();
        if (y <= 5) {
            angle = 360 - angle;
            x = plane.getX();
        }

        plane.clearTransforms();
        if (angle > 90 && angle < 270)
            plane.reflectVertically();

        plane.setX(x);
        plane.setY(y);
        plane.updateRotation(-angle);
    }
}
