package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Building extends Rectangle {
    private final int HEIGHT = 75;
    private final int WIDTH = 95;
    private final int VALUE = 1;
    private boolean isHit = false;

    public Building(double x, double y) {
        super(x, y, 95, 75);
        this.setFill(new ImagePattern(new Image(getClass().getResource(FilePath.BUILDING.getFilePath()).toExternalForm())));
    }

    public boolean getIsHit() {
        return isHit;
    }

    public void setHit(boolean hit) {
        isHit = hit;
    }

    public int getVALUE() {
        return VALUE;
    }
}
