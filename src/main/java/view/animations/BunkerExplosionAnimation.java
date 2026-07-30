package view.animations;


import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.Building;
import model.Bunker;
import model.FilePath;
import model.Game;

import java.util.ArrayList;

public class BunkerExplosionAnimation extends Transition {
    private final Bunker bunker;
    private final Pane pane;
    private Game game;
    private ArrayList<Image> explosionImages = new ArrayList<>();
    private Timeline timeline;

    public BunkerExplosionAnimation(Game game, Pane pane, Bunker bunker) {
        this.game = game;
        this.pane = pane;
        this.bunker = bunker;
        loadExplosionImages();
        createExplosionTimeline();
        new MediaPlayer(new Media(getClass().getResource(FilePath.BUNKER_BUILDING_EXPLOSION.getFilePath()).toString())).setAutoPlay(true);
    }

    private void loadExplosionImages() {
        for (int i = 1; i <= 12; i++)
            explosionImages.add(new Image(getClass().getResource("/Images/Game/bunkerAndBuildingExp/" + i + ".png").toExternalForm()));
    }

    private void createExplosionTimeline() {
        timeline = new Timeline();
        for (int i = 0; i < explosionImages.size(); i++) {
            final int index = i;
            timeline.getKeyFrames().add(new KeyFrame(Duration.millis(i * 150), event -> {
                bunker.setFill(new ImagePattern(explosionImages.get(index)));
            }));
        }
        timeline.setOnFinished(event -> {
            game.getAnimations().remove(this);
            pane.getChildren().remove(bunker);
            game.getObjects().getChildren().remove(bunker);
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
