package view.animations;

//import controller.GameController;
//import javafx.animation.Transition;
//import javafx.scene.layout.Pane;
//import javafx.scene.media.Media;
//import javafx.scene.media.MediaPlayer;
//import javafx.util.Duration;
//import model.FilePath;
//import model.Game;
//import model.Missile;
//import model.Plane;
//
//public class TankShootingAnimation extends Transition {
//
//    private final Game game;
//    private final Pane pane;
//    private final Missile missile;
//    private double SPEEDX = 1.6;
//    private double SPEEDY = 0.3;
//    private Plane plane;
//    private final double acceleration = 0.03;
//    double sX;
//    double sY;
//    private double shotAngle;
//
//    public TankShootingAnimation(Pane pane, Game game, Missile missile, Plane plane, double shotAngle, boolean isBomb) {
//        this.pane = pane;
//        this.game = game;
//        this.missile = missile;
//        this.plane = plane;
//        this.shotAngle = shotAngle;
//        this.setCycleDuration(Duration.millis(100));
//        this.setCycleCount(-1);
//        sY = (Math.abs(Math.sin(Math.toRadians(shotAngle))) * SPEEDY);
//        sX = Math.cos(Math.toRadians(shotAngle)) * SPEEDX;
//    }
//
//    @Override
//    protected void interpolate(double frac) {
//        double y = missile.getY() + sY;
//        sY += acceleration;
//        double x = missile.getX() + sX;
//
//        missile.setRotate(shotAngle);
//
//        if (plane.getBoundsInParent().intersects(missile.getBoundsInParent()))
//            intersection();
//        checkRemoveMissile(x, y);
//
//        missile.setY(y);
//        missile.setX(x);
//    }
//
//    private void checkRemoveMissile(double x, double y) {
//        final double GROUND = (6 * game.getHEIGHT()) / 7;
//        if (y >= (GROUND) - missile.getHEIGHT() - 5 || x < 0 || x > game.getWIDTH()) {
//            pane.getChildren().remove(missile);
//            this.stop();
//            if (isBomb && y >= (GROUND) - missile.getHEIGHT() - 5)
//                new RadioactiveBombAnimation(game, missile, pane).play();
//            else if (y >= (GROUND) - missile.getHEIGHT() - 5)
//                new MissileExplosionAnimation(game, missile, pane).play();
//            GameController.setIsMissileActive(false);
//        }
//    }
//
//    private void intersection() {
//        new MediaPlayer(new Media(getClass().getResource(FilePath.TANK_EXPLOSION.getFilePath()).toString())).setAutoPlay(true);
//        game.setHitPoint(game.getHitPoint() - 1);
//
//    }
