package view.animations;

import controller.GameController;
import javafx.animation.Transition;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.*;
import javafx.scene.shape.Rectangle;


public class ShootingAnimation extends Transition {
    private final Game game;
    private final Pane pane;
    private final Missile missile;
    private double SPEEDX = 1.6;
    private double SPEEDY = 0.3;
    private Plane plane;
    private final double acceleration = 0.03;
    double sX;
    double sY;
    private double shotAngle;
    private boolean isBomb; // This is for radioactive bomb explosion animation.


    public ShootingAnimation(Pane pane, Game game, Missile missile, double angle, Plane plane, double shotAngle, boolean isBomb) {
        this.pane = pane;
        this.game = game;
        this.missile = missile;
        this.plane = plane;
        this.isBomb = isBomb;
        this.shotAngle = shotAngle;
        this.setCycleDuration(Duration.millis(100));
        this.setCycleCount(-1);
        sY = (Math.abs(Math.sin(Math.toRadians(shotAngle))) * SPEEDY);
        sX = Math.cos(Math.toRadians(shotAngle)) * SPEEDX;
    }

    @Override
    protected void interpolate(double frac) {
        double y = missile.getY() + sY;
        sY += acceleration;
        double x = missile.getX() + sX;

        missile.setRotate(shotAngle);

        checkIntersection();
        checkRemoveMissile(x, y);

        missile.setY(y);
        missile.setX(x);
    }

    private void checkIntersection() {
        for (Node child : game.getObjects().getChildren()) {
            // intersects() method check the intersection of objects.
            if (child.getBoundsInParent().intersects(missile.getBoundsInParent())) {
                if (child instanceof Tank)
                    intersectionWithTank((Tank) child);
                else if (child instanceof Tree)
                    intersectionWithTree((Tree) child);
                else if (child instanceof Truck)
                    intersectionWithTruck((Truck) child);
                else if (child instanceof Building)
                    intersectionWithBuilding((Building) child);
                else if (child instanceof Bunker)
                    intersectionWithBunker((Bunker) child);
                game.setSuccessfulShots(game.getSuccessfulShots() + 1);
                game.setSuccessfulShotsInThisWave(game.getSuccessfulShotsInThisWave() + 1);
            }
        }
    }

    private void intersectionWithTank(Tank tank) {
        MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource(FilePath.TANK_EXPLOSION.getFilePath()).toString()));
        mediaPlayer.setAutoPlay(true);

        if (tank.getIsHit()) return;
        tank.setHit(true);

        game.setKill(game.getKill() + tank.getVALUE());
        tank.getTankAnimation().stop();
        game.getAnimations().remove(tank.getTankAnimation());

        TankExplosionAnimation tankExplosionAnimation = new TankExplosionAnimation(game, pane, tank);
        game.getAnimations().add(tankExplosionAnimation);
        tankExplosionAnimation.play();

        GameController.setIsMissileActive(false);
        pane.getChildren().remove(missile);
        this.stop();
        if (isBomb) // This is for radioactive bomb explosion animation.
            new RadioactiveBombAnimation(game, missile, pane).play();
        pane.getChildren().remove(tank);
    }

    private void intersectionWithTruck(Truck truck) {
        MediaPlayer mediaPlayer = new MediaPlayer(new Media(getClass().getResource(FilePath.TRUCK_EXPLOSION.getFilePath()).toString()));
        mediaPlayer.setAutoPlay(true);

        if (truck.getIsHit()) return;
        truck.setHit(true);

        game.setKill(game.getKill() + truck.getVALUE());
        truck.getTruckAnimation().stop();
        game.getAnimations().remove(truck.getTruckAnimation());

        TruckExplosionAnimation truckExplosionAnimation = new TruckExplosionAnimation(game, truck);
        truckExplosionAnimation.play();
        game.getAnimations().add(truckExplosionAnimation);

        GameController.setIsMissileActive(false);
        pane.getChildren().remove(missile);
        this.stop();
        if (isBomb)
            new RadioactiveBombAnimation(game, missile, pane).play();
    }

    private void intersectionWithTree(Tree tree) {
        if (tree.getIsHit()) return;
        tree.setHit(true);

        game.setKill(game.getKill() + tree.getVALUE());
        TreeExplosionAnimation treeExplosionAnimation = new TreeExplosionAnimation(game, tree);
        treeExplosionAnimation.play();
        game.getAnimations().add(treeExplosionAnimation);

        GameController.setIsMissileActive(false);
        pane.getChildren().remove(missile);
        this.stop();
        if (isBomb)
            new RadioactiveBombAnimation(game, missile, pane).play();
    }

    private void intersectionWithBuilding(Building building) {
        if (building.getIsHit()) return;
        building.setHit(true);

        game.setKill(game.getKill() + building.getVALUE());
        BuildingExplosionAnimation buildingExplosionAnimation = new BuildingExplosionAnimation(game, pane, building);
        buildingExplosionAnimation.play();
        game.getAnimations().add(buildingExplosionAnimation);

        bonusRadioactive(building);

        GameController.setIsMissileActive(false);
        pane.getChildren().remove(missile);
        this.stop();
        if (isBomb)
            new RadioactiveBombAnimation(game, missile, pane).play();
    }

    private void bonusRadioactive(Building building) {
        Rectangle bonusRadioactive = new Rectangle((int) (building.getX() + (building.getWidth() - 30) / 2), (int) (building.getY() - 30), 30, 30);
        bonusRadioactive.setFill(new ImagePattern(new Image(getClass().getResource(FilePath.BONUS_RADIOACTIVE.getFilePath()).toExternalForm())));
        BonusRadioactiveAnimation bonusRadioactiveAnimation = new BonusRadioactiveAnimation(game, bonusRadioactive, plane, pane);
        game.getAnimations().add(bonusRadioactiveAnimation);
        bonusRadioactiveAnimation.play();
        pane.getChildren().add(bonusRadioactive);
    }

    private void intersectionWithBunker(Bunker bunker) {
        if (bunker.getIsHit()) return;
        bunker.setHit(true);

        game.setKill(game.getKill() + bunker.getVALUE());
        new BunkerExplosionAnimation(game, pane, bunker).play();

        bonusCluster(bunker);

        GameController.setIsMissileActive(false);
        pane.getChildren().remove(missile);
        this.stop();
        if (isBomb)
            new RadioactiveBombAnimation(game, missile, pane).play();
    }

    private void bonusCluster(Bunker bunker) {
        Rectangle bonusCluster = new Rectangle((int) (bunker.getX() + (bunker.getWidth() - 30) / 2), (int) (bunker.getY() - 30), 30, 30);
        bonusCluster.setFill(new ImagePattern(new Image(getClass().getResource(FilePath.BONUS_CLUSTER.getFilePath()).toExternalForm())));
        BonusClusterAnimation bonusClusterAnimation = new BonusClusterAnimation(game, bonusCluster, plane, pane);
        game.getAnimations().add(bonusClusterAnimation);
        bonusClusterAnimation.play();

        pane.getChildren().add(bonusCluster);
    }

    private void checkRemoveMissile(double x, double y) {
        final double GROUND = (6 * game.getHEIGHT()) / 7;
        if (y >= (GROUND) - missile.getHEIGHT() - 5 || x < 0 || x > game.getWIDTH()) {
            pane.getChildren().remove(missile);
            this.stop();
            if (isBomb && y >= (GROUND) - missile.getHEIGHT() - 5)
                new RadioactiveBombAnimation(game, missile, pane).play();
            else if (y >= (GROUND) - missile.getHEIGHT() - 5)
                new MissileExplosionAnimation(game, missile, pane).play();
            GameController.setIsMissileActive(false);
        }
    }
}
