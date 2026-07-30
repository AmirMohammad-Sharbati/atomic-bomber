package view.animations;

import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import model.Game;
import model.Plane;

public class BonusRadioactiveAnimation extends Transition {
    private Game game;
    private Rectangle bonusRadioactive;
    private Plane plane;
    private Pane pane;
    private boolean doesGameHaveRadioactive;

    public BonusRadioactiveAnimation(Game game, Rectangle bonusRadioactive, Plane plane, Pane pane) {
        this.game = game;
        this.bonusRadioactive = bonusRadioactive;
        this.plane = plane;
        this.pane = pane;
        doesGameHaveRadioactive = true;
        this.setCycleCount(INDEFINITE);
        this.setCycleDuration(Duration.millis(500));
    }

    @Override
    protected void interpolate(double frac) {
        double speed = 0.3;
        double y = bonusRadioactive.getY() - speed;
        bonusRadioactive.setY(y);
        getRadioactiveBomb();
        if (y < -30 || !doesGameHaveRadioactive) {
            game.getAnimations().remove(this);
            this.stop();
        }
    }

    public void getRadioactiveBomb() {
        if (bonusRadioactive.getBoundsInParent().intersects(plane.getBoundsInParent())) {
            game.setRadioactiveBombNumber(game.getRadioactiveBombNumber() + 1);
            pane.getChildren().remove(bonusRadioactive);
            doesGameHaveRadioactive = false;
        }
    }
}
