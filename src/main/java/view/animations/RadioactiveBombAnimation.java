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

public class RadioactiveBombAnimation extends Transition {
    private double width = 100;
    private double height = 110;
    private Game game;
    private Pane pane;
    private Rectangle blackSmoke;
    private ArrayList<Image> explosionImages = new ArrayList<>();
    private Timeline timeline;

    public RadioactiveBombAnimation(Game game, Missile bomb, Pane pane) {
        this.game = game;
        this.pane = pane;
        blackSmoke = new Rectangle(bomb.getX() - width / 2 - 20, game.getHEIGHT() * 6 / 7 - height, width, height + 20);
        blackSmoke.setFill(new ImagePattern(new Image(getClass().getResource(FilePath.RADIOACTIVE_BOMB_EXPLOSION.getFilePath()).toExternalForm())));
        pane.getChildren().add(blackSmoke);
        loadExplosionImages();
        createExplosionTimeline();
        new MediaPlayer(new Media(getClass().getResource(FilePath.TANK_EXPLOSION.getFilePath()).toString())).setAutoPlay(true);
    }

    private void loadExplosionImages() {
        for (int i = 1; i <= 18; i++)
            explosionImages.add(new Image(getClass().getResource("/Images/Game/blackExp/" + i + ".png").toExternalForm()));
    }

    private void createExplosionTimeline() {
        timeline = new Timeline();
        for (int i = 0; i < explosionImages.size(); i++) {
            final int index = i;
            timeline.getKeyFrames().add(new KeyFrame(Duration.millis(i * 140), event -> {
                blackSmoke.setFill(new ImagePattern(explosionImages.get(index)));
            }));
        }
        timeline.setOnFinished(event -> {
            pane.getChildren().remove(blackSmoke);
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
