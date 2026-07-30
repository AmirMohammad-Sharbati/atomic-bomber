package view.animations;

import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.FilePath;
import model.Game;
import model.Truck;

public class TruckExplosionAnimation extends Transition {
    private final Truck truck;
    private Game game;

    public TruckExplosionAnimation(Game game, Truck truck) {
        this.game = game;
        this.truck = truck;
        this.setCycleCount(1);
        this.setCycleDuration(Duration.seconds(2));
    }

    @Override
    protected void interpolate(double frac) {
        truck.setFill(new ImagePattern(new Image(FilePath.FIRE.getFilePath())));
        this.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                game.getAnimations().remove(TruckExplosionAnimation.this);
                game.getObjects().getChildren().remove(truck);
            }
        });
    }
}
