package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Scale;

public class Plane extends Rectangle {
    private final double WIDTH = 45;
    private final double HEIGHT = 15;
    private final Game game;

    public Plane(Game game) {
        super(45, 15);
        this.game = game;
        setX(game.getWIDTH() / 3);
        setY((game.getHEIGHT() / 2) - 100);
        setFill(new ImagePattern(new Image(Plane.class.getResource(FilePath.PLANE.getFilePath()).toExternalForm())));
    }

    public double getWIDTH() {
        return WIDTH;
    }

    public double getHEIGHT() {
        return HEIGHT;
    }

    public void updateRotation(int angle) {
        setRotate(angle);
    }

    public void reflectVertically() {
        getTransforms().add(new Scale(1, -1, this.getX(), this.getY()));
    }

    public void clearTransforms() {
        getTransforms().clear();
    }

    public double getAngle() {
        if (getRotate() < 0)
            return (360 + getRotate()) % 360;
        return (360 - getRotate()) % 360;
    }
}