package view.animations;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import model.FilePath;
import model.Game;
import model.Missile;

import java.util.ArrayList;

public class MissileExplosionAnimation extends Transition {
    private double width = 40;
    private double height = 80;
    private Game game;
    private Missile missile;
    private Pane pane;
    private Rectangle fire;
    private ArrayList<Image> explosionImages = new ArrayList<>();
    private Timeline timeline;

    public MissileExplosionAnimation(Game game, Missile missile, Pane pane) {
        this.game = game;
        this.missile = missile;
        this.pane = pane;
        this.setCycleCount(30);
        this.setCycleDuration(Duration.millis(100));
        fire = new Rectangle(this.missile.getX() - width / 2 - 20, game.getHEIGHT() * 6 / 7 - height, width, height);
        pane.getChildren().add(fire);
        loadExplosionImages();
        createExplosionTimeline();
        new MediaPlayer(new Media(getClass().getResource(FilePath.BUNKER_BUILDING_EXPLOSION.getFilePath()).toString())).setAutoPlay(true);
    }

    private void loadExplosionImages() {
        for (int i = 1; i <= 16; i++)
            explosionImages.add(new Image(getClass().getResource("/Images/Game/missileExp/" + i + ".png").toExternalForm()));
    }

    private void createExplosionTimeline() {
        timeline = new Timeline();
        for (int i = 0; i < explosionImages.size(); i++) {
            final int index = i;
            timeline.getKeyFrames().add(new KeyFrame(Duration.millis(i * 140), event -> {
                fire.setFill(new ImagePattern(explosionImages.get(index)));
            }));
        }
        timeline.setOnFinished(event -> {
            pane.getChildren().remove(fire);
            game.getAnimations().remove(this);
        });
    }

    public void play() {
        game.getAnimations().add(this);
        timeline.play();
    }

    @Override
    protected void interpolate(double frac) {
    }
}
