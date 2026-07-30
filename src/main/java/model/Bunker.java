package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Bunker extends Rectangle {
    private final int HEIGHT = 70;
    private final int WIDTH = 90;
    private final int VALUE = 1;
    private boolean isHit = false;

    public Bunker(double x, double y) {
        super(x, y, 90, 70);
        this.setFill(new ImagePattern(new Image(getClass().getResource(FilePath.BUNKER.getFilePath()).toExternalForm())));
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
