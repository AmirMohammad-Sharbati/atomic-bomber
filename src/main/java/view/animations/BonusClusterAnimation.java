package view.animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import model.Game;
import model.Plane;

public class BonusClusterAnimation extends Transition {
    private Game game;
    private Rectangle bonusCluster;
    private Plane plane;
    private Pane pane;
    private boolean doesGameHaveCluster;

    public BonusClusterAnimation(Game game, Rectangle bonusCluster, Plane plane, Pane pane) {
        this.game = game;
        this.bonusCluster = bonusCluster;
        this.plane = plane;
        this.pane = pane;
        doesGameHaveCluster = true;
        this.setCycleCount(INDEFINITE);
        this.setCycleDuration(Duration.millis(500));
    }

    @Override
    protected void interpolate(double frac) {
        double speed = 0.3;
        double y = bonusCluster.getY() - speed;
        bonusCluster.setY(y);
        getClusterBomb();
        if (y < -30 || !doesGameHaveCluster) {
            game.getAnimations().remove(this);
            this.stop();
        }
    }

    public void getClusterBomb() {
        if (bonusCluster.getBoundsInParent().intersects(plane.getBoundsInParent())) {
            game.setClusterBombNumber(game.getClusterBombNumber() + 1);
            pane.getChildren().remove(bonusCluster);
            doesGameHaveCluster = false;
        }
    }
}
