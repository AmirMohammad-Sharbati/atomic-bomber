package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.animations.PlaneMovement;

public class Missile extends Rectangle {
    private final double WIDTH = 20;
    private final double HEIGHT = 8;

    public Missile(Plane plane) {
        super(20, 8);
        int angle = PlaneMovement.getAngle();

        setX(plane.getX() + ((plane.getWIDTH() - WIDTH) * Math.cos(Math.toRadians(angle))) + 8);
        setY(plane.getY() + ((plane.getWIDTH() - WIDTH) * Math.sin(Math.toRadians(-angle))) + 5);
        if (angle > 90 && angle < 270) {
            setX(getX() + ((plane.getWIDTH() - WIDTH) * Math.sin(Math.toRadians(-angle))));
            setY(getY() + 5);
        }
        this.setFill(new ImagePattern(new Image(Missile.class.getResource(FilePath.ROCKET.getFilePath()).toExternalForm())));
    }

    public Missile(Tank tank, Plane plane, double x, double y) {
        super(x, y, 25, 15);
        this.setFill(new ImagePattern(new Image(Missile.class.getResource(FilePath.ROCKET.getFilePath()).toExternalForm())));
    }

    public double getHEIGHT() {
        return HEIGHT;
    }
}
