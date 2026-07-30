package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.animations.TruckAnimation;

public class Truck extends Rectangle {
    private final int HEIGHT = 30;
    private final int WIDTH = 55;
    private final int VALUE = 2;
    private boolean isHit = false;
    private TruckAnimation truckAnimation;

    public Truck(double x, double y) {
        super(x, y - 30, 55, 30);
        this.setFill(new ImagePattern(new Image(getClass().getResource(FilePath.TRUCK.getFilePath()).toExternalForm())));
    }

    public TruckAnimation getTruckAnimation() {
        return truckAnimation;
    }

    public void setTruckAnimation(TruckAnimation truckAnimation) {
        this.truckAnimation = truckAnimation;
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
