package view.animations;

import javafx.animation.Transition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.util.Duration;
import model.FilePath;
import model.Game;
import model.Tree;

public class TreeExplosionAnimation extends Transition {
    private final Tree tree;
    private Game game;

    public TreeExplosionAnimation(Game game, Tree tree) {
        this.game = game;
        this.tree = tree;
        this.setCycleCount(1);
        this.setCycleDuration(Duration.seconds(2));
    }

    @Override
    protected void interpolate(double frac) {
        tree.setFill(new ImagePattern(new Image(FilePath.SMOKE.getFilePath())));
        this.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                game.getObjects().getChildren().remove(tree);
                game.getAnimations().remove(TreeExplosionAnimation.this);
            }
        });
    }
}
