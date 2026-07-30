package controller;

import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import model.FilePath;
import model.Game;
import model.Missile;
import model.Plane;
import view.GameLauncher;
import view.animations.PlaneMovement;
import view.animations.ShootingAnimation;

public class GameController {
    private static boolean isMissileActive = false;

    public static void planeMovementWithArrows(javafx.scene.input.KeyEvent keyEvent, Plane plane, Game game) {
        switch (keyEvent.getCode()) {
            case RIGHT:
                moveRight();
                break;
            case LEFT:
                moveLeft();
                break;
            case UP:
                moveUp(plane, game.getHEIGHT());
                break;
            case DOWN:
                moveDown(plane, game.getHEIGHT());
                break;
        }
    }

    public static void planeMovementWithASDW(KeyEvent keyEvent, Plane plane, Game game) {
        switch (keyEvent.getCode()) {
            case D:
                moveRight();
                break;
            case A:
                moveLeft();
                break;
            case W:
                moveUp(plane, game.getHEIGHT());
                break;
            case S:
                moveDown(plane, game.getHEIGHT());
                break;
        }
    }

    public static void moveRight() {
        int angle = PlaneMovement.getAngle();
        if (angle > 180)
            PlaneMovement.setAngle(angle + 15);
        else if (angle != 0)
            PlaneMovement.setAngle(angle - 15);
    }

    public static void moveLeft() {
        int angle = PlaneMovement.getAngle();
        if (angle < 180)
            PlaneMovement.setAngle(angle + 15);
        else if (angle > 180)
            PlaneMovement.setAngle(angle - 15);
    }

    public static void moveUp(Plane plane, double width) {
        int angle = PlaneMovement.getAngle();
        if (angle < 90 || angle > 270)
            PlaneMovement.setAngle(angle + 15);
        else if (angle != 90)
            PlaneMovement.setAngle(angle - 15);
    }

    public static void moveDown(Plane plane, double width) {
        int angle = PlaneMovement.getAngle();
        if ((0 < angle && angle < 90) || angle > 270)
            PlaneMovement.setAngle(angle - 15);
        else if (angle != 270 && angle != 0)
            PlaneMovement.setAngle(angle + 15);
        else if (angle == 0)
            PlaneMovement.setAngle(angle + 345);
    }

    public static void cheatCode(KeyEvent keyEvent, Game game, GameLauncher gameLauncher) throws Exception {
        if (keyEvent.getCode() == KeyCode.G)
            game.setRadioactiveBombNumber(game.getRadioactiveBombNumber() + 1);
        else if (keyEvent.getCode() == KeyCode.CONTROL)
            game.setClusterBombNumber(game.getClusterBombNumber() + 1);
        else if (keyEvent.getCode() == KeyCode.T)
            gameLauncher.createTankInRandomX();
        else if (keyEvent.getCode() == KeyCode.H)
            game.setHitPoint(game.getHitPoint() + 1);
        else if (keyEvent.getCode() == KeyCode.P)
            gameLauncher.finishWave();
    }

    public static void shot(KeyEvent keyEvent, Pane pane, Plane plane, Game game) {
        if (keyEvent.getCode() == KeyCode.SPACE)
            GameController.shoot(pane, plane, game, plane.getAngle());
        else if (keyEvent.getCode() == KeyCode.R && game.getRadioactiveBombNumber() > 0)
            GameController.radioactiveBombShot(pane, plane, game);
        else if (keyEvent.getCode() == KeyCode.C && game.getClusterBombNumber() > 0)
            GameController.clusterBombShot(pane, plane, game);
    }

    public static void shoot(Pane pane, Plane plane, Game game, double shotAngle) {
        Missile missile = new Missile(plane);
        int planeIndex = pane.getChildren().indexOf(plane);
        pane.getChildren().add(planeIndex, missile); // The missile goes behind the plane.
        new ShootingAnimation(pane, game, missile, PlaneMovement.getAngle(), plane, shotAngle, false).play();
        isMissileActive = true;
        game.setAllShots(game.getAllShots() + 1);
        game.setAllShotsInThisWave(game.getAllShotsInThisWave() + 1);
    }

    public static void radioactiveBombShot(Pane pane, Plane plane, Game game) {
        Missile bomb = new Missile(plane);
        int planeIndex = pane.getChildren().indexOf(plane);
        pane.getChildren().add(planeIndex, bomb);

        bomb.setFill(new ImagePattern(new Image(GameController.class.getResource(FilePath.RADIOACTIVE_BOMB.getFilePath()).toExternalForm())));

        ShootingAnimation shootingAnimation = new ShootingAnimation(pane, game, bomb, PlaneMovement.getAngle(), plane, plane.getAngle(), true);
        shootingAnimation.play();

        isMissileActive = true;
        game.setAllShots(game.getAllShots() + 1);
        game.setAllShotsInThisWave(game.getAllShotsInThisWave() + 1);
        game.setRadioactiveBombNumber(game.getRadioactiveBombNumber() - 1);

    }

    public static void clusterBombShot(Pane pane, Plane plane, Game game) {
        for (int i = 1; i < 6; i++) {
            if (plane.getAngle() < 90 || plane.getAngle() > 270)
                shoot(pane, plane, game, 15 * i);
            else shoot(pane, plane, game, 180 - (15 * i));
        }
        game.setAllShots(game.getAllShots() - 4);
        game.setAllShotsInThisWave(game.getAllShotsInThisWave() - 4);
        game.setClusterBombNumber(game.getClusterBombNumber() - 1);
    }

    public static boolean isMissileActive() {
        return isMissileActive;
    }

    public static void setIsMissileActive(boolean isMissileActive) {
        GameController.isMissileActive = isMissileActive;
    }

}
