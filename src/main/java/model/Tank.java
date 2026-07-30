package model;

import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import view.GameLauncher;
import view.animations.TankAnimation;

public class Tank extends Rectangle {
    private final int HEIGHT = 25;
    private final int WIDTH = 50;
    private final int VALUE = 3;
    private boolean isHit = false;
    private TankAnimation tankAnimation;
    private boolean canShoot = false;
    private Plane plane;
    private Pane pane;

    public Tank(double x, double y, boolean canShoot, Plane plane, Pane pane) {
        super(x, y - 25, 50, 25);
        this.pane = pane;
        this.plane = plane;
        this.canShoot = canShoot;
        this.setFill(new ImagePattern(new Image(Tank.class.getResource(FilePath.TANK.getFilePath()).toExternalForm())));
        if (canShoot)
            this.setFill(new ImagePattern(new Image(Tank.class.getResource(FilePath.SHOOTABLE_TANK.getFilePath()).toExternalForm())));
    }

    public TankAnimation getTankAnimation() {
        return tankAnimation;
    }

    public void setTankAnimation(TankAnimation tankAnimation) {
        this.tankAnimation = tankAnimation;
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

    public void shoot() {
        Missile missile = new Missile(this, plane, this.getX() + this.getWidth(), this.getY()); // Assuming you have a Bullet class
        pane.getChildren().add(missile);
        // new TankShootingAnimation(pane, ).play();
    }

    public void checkAndShoot(double planeX, double planeY) {
        if (this.canShoot) {
            double distance = Math.sqrt(Math.pow((planeX - this.getX()), 2) + Math.pow((planeY - this.getY()), 2));
            int SHOOTING_DISTANCE = 200 * Game.getHardship(); // 200 for easy level.
            if (distance < SHOOTING_DISTANCE)
                shoot();
        }
    }
}
