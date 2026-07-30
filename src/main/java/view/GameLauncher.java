package view;

import controller.ApplicationController;
import controller.GameController;
import controller.ScoreboardController;
import controller.SettingController;
import javafx.animation.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.*;
import view.animations.PlaneExplosionAnimation;
import view.animations.PlaneMovement;
import view.animations.TankAnimation;
import view.animations.TruckAnimation;

public class GameLauncher extends Application {
    private final double WIDTH = 1100;
    private final double HEIGHT = 700;
    private final double GROUND = 6 * HEIGHT / 7;
    private Plane plane;
    private Pane pane;
    private final Game game;
    private static boolean isArrowKey = true; // This field is for movement control, true for arrows and false for w,a,s,d.
    private Timeline tanks;
    private Timeline trucks;
    private MediaPlayer mediaPlayer;
    private Scene scene;
    private boolean isGameOver = false;

    public static void main(String[] args) {
        launch(args);
    }

    public GameLauncher(User user) {
        game = new Game(user);
        if (User.getLoggedInUser() != null)
            setMusic(User.getLoggedInUser().getMusicNumber());
        else setMusic(1); // for guest login
    }

    public Scene getScene() {
        return scene;
    }

    public Game getGame() {
        return game;
    }

    public void setMusic(int number) {
        if (number == 0) {
            if (mediaPlayer != null)
                mediaPlayer.stop(); // This is for mute.
            return;
        }
        if (mediaPlayer != null)
            mediaPlayer.stop();
        mediaPlayer = new MediaPlayer(new Media(getClass().getResource("/Media/music" + number + ".mp3").toString()));
        mediaPlayer.setAutoPlay(true);
        if (User.getLoggedInUser() != null)
            User.getLoggedInUser().setMusicNumber(number);
    }

    @Override
    public void start(Stage stage) throws Exception {
        isGameOver = false;
        pane = new Pane();
        setScreenSize(pane);

        pane.setBackground(createBackgroundImage());
        createGrass();
        createPlane();

        showInformation();
        createPauseButton();

        createTankGroup();
        createTruckGroup();
        createBunkerGroup();
        createBuildingGroup();
        createTreeGroup();

        checkFinishWave();

        Timeline collisionChecker = new Timeline(new KeyFrame(Duration.seconds(1), event -> checkCollision()));
        collisionChecker.setCycleCount(Timeline.INDEFINITE);
        collisionChecker.play();

        pane.getChildren().add(game.getObjects());
        scene = new Scene(pane);
        stage.setScene(scene);
        stage.centerOnScreen();

        SettingController.showPageBlackAndWhite(stage); // If user set it, the game will be black and white.
        stage.show();

        plane.requestFocus();
    }

    private boolean goNextWave() {
        for (Node child : game.getObjects().getChildren())
            if (!(child instanceof Tree))
                return false;
        return true;
    }

    private void setScreenSize(Pane pane) {
        pane.setMinHeight(HEIGHT);
        pane.setMaxHeight(HEIGHT);
        pane.setMinWidth(WIDTH);
        pane.setMaxWidth(WIDTH);
    }

    private Background createBackgroundImage() {
        Image skyImage = new Image(Game.class.getResource(FilePath.SKY.getFilePath()).toExternalForm(), WIDTH, HEIGHT, false, false);
        return new Background(new BackgroundImage(skyImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT));
    }

    private void createGrass() {
        Rectangle grass = new Rectangle(WIDTH, HEIGHT / 7);
        grass.setFill(Color.GREEN);
        grass.setY(GROUND);
        pane.getChildren().add(grass);
    }

    public void createPlane() {
        plane = new Plane(game);
        PlaneMovement planeMovement = new PlaneMovement(game, plane, pane);

        plane.setOnKeyPressed(keyEvent -> {
            if (isArrowKey) GameController.planeMovementWithArrows(keyEvent, plane, game);
            else GameController.planeMovementWithASDW(keyEvent, plane, game);

            if (!GameController.isMissileActive())
                GameController.shot(keyEvent, pane, plane, game);
            try {
                GameController.cheatCode(keyEvent, game, this);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        pane.getChildren().add(plane);
        plane.requestFocus();
        planeMovement.play();
    }

    public void createTankInRandomX() {
        double x = 5 + (WIDTH - 10) * ApplicationController.random.nextDouble();
        Tank tank = new Tank(x, GROUND, false, plane, pane);
        double speed = ApplicationController.random.nextBoolean() ? generateRandomSpeed() : -generateRandomSpeed();
        tank.setScaleX(speed < 0 ? -1 : 1); // The tank image reflects when changing direction.

        tank.setTankAnimation(new TankAnimation(game, tank, speed));
        tank.getTankAnimation().play();
        game.getAnimations().add(tank.getTankAnimation());
        game.getObjects().getChildren().add(tank);
    }

    public static void setIsArrowKey(boolean isArrowKey) {
        GameLauncher.isArrowKey = isArrowKey;
    }

    private void createTank(boolean canShoot) {
        double x = ApplicationController.random.nextBoolean() ? 5 : WIDTH - 55;
        Tank tank = new Tank(x, GROUND, canShoot, plane, pane);
        double speed = (x == 5) ? generateRandomSpeed() : -generateRandomSpeed();
        // At first, x is generated random (0 or WIDTH) and based on that, then speed becomes positive or negative.

        tank.setScaleX(speed < 0 ? -1 : 1); // The tank image reflects when changing direction.

        tank.setTankAnimation(new TankAnimation(game, tank, speed));
        tank.getTankAnimation().play();
        game.getAnimations().add(tank.getTankAnimation());
        game.getObjects().getChildren().add(tank);
    }

    private double generateRandomSpeed() {
        // min + (max - min) * random.nextDouble() ==> For generating random number between min and max
        return Game.getHardship() * (0.2 + 0.6 * ApplicationController.random.nextDouble()); // 0.2 < |speed| < 0.8 in easy level
    }

    private void createTankGroup() {
        tanks = new Timeline(new KeyFrame(Duration.seconds(5), actionEvent -> createTank(false)));
        tanks.setCycleCount(3);
        tanks.play();
    }

    private void createTruck() {
        double x = ApplicationController.random.nextBoolean() ? 5 : WIDTH - 60;
        Truck truck = new Truck(x, GROUND);
        double speed = (x == 5) ? generateRandomSpeed() : -generateRandomSpeed();

        truck.setScaleX(speed < 0 ? -1 : 1);
        truck.setTruckAnimation(new TruckAnimation(game, plane, pane, truck, speed));
        truck.getTruckAnimation().play();
        game.getAnimations().add(truck.getTruckAnimation());
        game.getObjects().getChildren().add(truck);
    }

    private void createTruckGroup() {
        trucks = new Timeline(new KeyFrame(Duration.seconds(3), actionEvent -> createTruck()));
        trucks.setCycleCount(2);
        trucks.play();
    }

    private void createBunker() {
        double x = 15 + (game.getWIDTH() - 15 - 90) * ApplicationController.random.nextDouble();
        Bunker bunker = new Bunker(x, GROUND - 70);
        game.getObjects().getChildren().add(bunker);
    }

    private void createBunkerGroup() {
        for (int i = 0; i < 2; i++)
            createBunker();
    }

    private void createBuilding() {
        double x = 15 + (game.getWIDTH() - 15 - 95) * ApplicationController.random.nextDouble();
        Building building = new Building(x, GROUND - 75);
        game.getObjects().getChildren().add(building);
    }

    private void createBuildingGroup() {
        for (int i = 0; i < 1; i++)
            createBuilding();
    }

    private void createTree() {
        double x = 10 + (game.getWIDTH() - 10 - 30) * ApplicationController.random.nextDouble();
        Tree tree = new Tree(x, GROUND - 60);
        game.getObjects().getChildren().add(tree);
    }

    private void createTreeGroup() {
        for (int i = 0; i < 3; i++)
            createTree();
    }

    private void showInformation() {
        VBox infoBox = new VBox();
        infoBox.setLayoutX(10);
        infoBox.setLayoutY(15);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setSpacing(7);

        Text killText = new Text();
        Text clusterText = new Text();
        Text radioactiveText = new Text();

        HBox killBox = createHBox(FilePath.KILLS_NUMBER.getFilePath(), killText, "Kills: ", game.getKill());
        HBox clusterBox = createHBox(FilePath.BONUS_CLUSTER.getFilePath(), clusterText, "Clusters: ", game.getClusterBombNumber());
        HBox radioactiveBox = createHBox(FilePath.BONUS_RADIOACTIVE.getFilePath(), radioactiveText, "radioactive: ", game.getRadioactiveBombNumber());

        Text waveNumberText = new Text("Wave: " + game.getWave());
        Text accuracyText = new Text("Accuracy: " + game.getAccuracy());

        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(500), event -> {
            killText.setText("Kills: " + game.getKill());
            clusterText.setText("Clusters: " + game.getClusterBombNumber());
            radioactiveText.setText("Radioactive: " + game.getRadioactiveBombNumber());
            waveNumberText.setText("Wave: " + game.getWave());
            accuracyText.setText("Accuracy: " + game.getAccuracy());
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        infoBox.getChildren().addAll(killBox, clusterBox, radioactiveBox, waveNumberText, accuracyText);
        pane.getChildren().add(infoBox);
    }

    public HBox createHBox(String imageURL, Text text, String context, int number) {
        HBox hBox = new HBox();
        hBox.setAlignment(Pos.CENTER);
        ImageView image = new ImageView(new Image(imageURL));
        text.setText(context + number);
        hBox.getChildren().addAll(image, text);
        return hBox;
    }

    private void createPauseButton() throws Exception {
        Button pauseButton = new Button("Pause");
        pauseButton.setPrefSize(70, 30);
        pauseButton.setLayoutX(game.getWIDTH() - 80);
        pauseButton.setLayoutY(10);
        pauseButton.setFocusTraversable(false); // if I don't write this line, program face to big bug!!

        PauseMenu.setGameLauncher(this);
        pauseButton.setOnMouseClicked(keyEvent -> {
            try {
                for (Transition transition : game.getAnimations())
                    transition.pause();
                new PauseMenu().start(ApplicationController.getStage());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        pane.getChildren().add(pauseButton);
    }

    private void checkCollision() {
        if (isGameOver)
            return;
        for (Node child : game.getObjects().getChildren()) {
            if (plane.getBoundsInParent().intersects(child.getBoundsInParent()) || plane.getY() >= (GROUND - 50)) {
                new PlaneExplosionAnimation(game, plane, pane).play();

                game.setHitPoint(game.getHitPoint() - 1);
                if (game.getHitPoint() <= 0) {
                    isGameOver = true;
                    finishGame(false);
                    break;
                } else createPlane();
                break;
            }
        }
    }

    private void checkFinishWave() {
        Timeline checkFinishWave = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            try {
                if (goNextWave())
                    finishWave();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }));
        checkFinishWave.setCycleCount(Timeline.INDEFINITE);
        checkFinishWave.play();
    }

    private void finishGame(boolean doYouWin) {
        isGameOver = true;
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("CONFIRMATION");
            alert.setHeaderText("Game over!");
            StringBuilder content = new StringBuilder();
            if (doYouWin)
                content.append("Congratulation! You won the game.\n");
            else content.append("Unfortunately you lose the game.\n");
            content.append("You could reach to wave ").append(game.getWave()).append("\n");
            content.append("Kills: ").append(game.getKill());
            content.append("    Accuracy: ").append(game.getAccuracy()).append("\n");

            alert.setContentText(content.toString());

            ButtonType returnButton = new ButtonType("Return to main menu.");

            alert.getButtonTypes().setAll(returnButton);
            alert.showAndWait();
            try {
                if (User.getLoggedInUser() == null)
                    new LoginAndRegisterMenu().start(ApplicationController.getStage());
                else
                    new MainMenu().start(ApplicationController.getStage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            ScoreboardController.addScore(game.getScore());
            ScoreboardController.saveScores();
            setMusic(0);
        });
    }

    public void finishWave() throws Exception {
        if (isGameOver)
            return;
        for (Node child : game.getObjects().getChildren()) {
            pane.getChildren().remove(child);
        }
        game.getObjects().getChildren().clear();

        if (game.getWave() == 3) {
            finishGame(true);
            return;
        } else if (game.getWave() == 1) {
            showAlert(Alert.AlertType.INFORMATION, "Wave over!", "Accuracy: " + game.getAccuracyInThisWave());
            this.start(ApplicationController.getStage());
            createTankWithShotAbility();
        } else if (game.getWave() == 2) {
            showAlert(Alert.AlertType.INFORMATION, "Wave over!", "Accuracy: " + game.getAccuracyInThisWave());
            this.start(ApplicationController.getStage());
            createTankWithShotAbility();
            createEnemyPlane();
        }
        game.setWave(game.getWave() + 1);
        game.setSuccessfulShotsInThisWave(0);
        game.setAllShotsInThisWave(0);
    }

    private void showAlert(Alert.AlertType alertType, String headerText, String contentText) throws Exception {
        Alert alert = new Alert(alertType);
        alert.setTitle(alertType.name());
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.show();
    }

    private void createEnemyPlane() {
        // I should set the [attack radius * hardship] and [time * (1 - hardship) * 0.25 + 1]
    }

    private void createTankWithShotAbility() {
//        createTank(true);
//        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
//            for (Node child : game.getObjects().getChildren()) {
//                if (child instanceof Tank)
//                    ((Tank)(child)).checkAndShoot(plane.getX(), plane.getY());
//            }
//        }));
//        timeline.setCycleCount(Timeline.INDEFINITE);
//        timeline.play();
//
    }


}
