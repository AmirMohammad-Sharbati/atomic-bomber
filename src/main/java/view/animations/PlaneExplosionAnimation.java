package view.animations;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.Transition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import model.FilePath;
import model.Game;
import model.Plane;

import java.util.ArrayList;

public class PlaneExplosionAnimation extends Transition {
    private Game game;
    private Pane pane;
    private ArrayList<Image> explosionImages = new ArrayList<>();
    private Timeline timeline;
    private Rectangle fire;
    ;

    public PlaneExplosionAnimation(Game game, Plane plane, Pane pane) {
        this.game = game;
        this.pane = pane;

        pane.getChildren().remove(plane);

        fire = new Rectangle(plane.getX(), plane.getY(), 70, 80);
        fire.setFill(new ImagePattern(new Image(getClass().getResource(FilePath.PLANE_EXP.getFilePath()).toExternalForm())));
        pane.getChildren().add(fire);

        loadExplosionImages();
        createExplosionTimeline();
    }

    private void loadExplosionImages() {
        for (int i = 1; i <= 12; i++)
            explosionImages.add(new Image(getClass().getResource("/Images/Game/bunkerAndBuildingExp/" + i + ".png").toExternalForm()));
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
            game.getAnimations().remove(PlaneExplosionAnimation.this);
            // gameLauncher.createPlane();
        });
    }

    public void play() {
        new MediaPlayer(new Media(getClass().getResource(FilePath.TRUCK_EXPLOSION.getFilePath()).toString())).setAutoPlay(true);
        game.getAnimations().add(this);
        timeline.play();
    }

    @Override
    protected void interpolate(double frac) {
    }
}
