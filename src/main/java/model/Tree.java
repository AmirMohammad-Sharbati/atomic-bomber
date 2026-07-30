package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

public class Tree extends Rectangle {
    private final int HEIGHT = 60;
    private final int WIDTH = 30;
    private final int VALUE = 0;
    private boolean isHit = false;

    public Tree(double x, double y) {
        super(x, y, 30, 60);
        this.setFill(new ImagePattern(new Image(getClass().getResource(FilePath.TREE.getFilePath()).toExternalForm())));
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
