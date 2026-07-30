package view.animations;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.Transition;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.Game;
import model.Tank;

import java.util.ArrayList;

public class TankExplosionAnimation extends Transition {
    private final Pane pane;
    private Game game;
    private ArrayList<Image> explosionImages = new ArrayList<>();
    private Timeline timeline;
    private Tank tank;

    public TankExplosionAnimation(Game game, Pane pane, Tank tank) {
        this.tank = tank;
        this.game = game;
        this.pane = pane;
        loadExplosionImages();
        createExplosionTimeline();
    }

    private void loadExplosionImages() {
        for (int i = 1; i <= 6; i++)
            explosionImages.add(new Image(getClass().getResource("/Images/Game/tankExp/destroy-" + i + ".png").toExternalForm()));
    }

    private void createExplosionTimeline() {
        timeline = new Timeline();
        for (int i = 0; i < explosionImages.size(); i++) {
            final int index = i;
            timeline.getKeyFrames().add(new KeyFrame(Duration.millis(i * 150), event -> {
                tank.setFill(new ImagePattern(explosionImages.get(index)));
            }));
        }
        timeline.setOnFinished(event -> {
            game.getAnimations().remove(this);
            pane.getChildren().remove(tank);
            game.getObjects().getChildren().remove(tank);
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
