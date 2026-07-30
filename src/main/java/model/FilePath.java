package model;

public enum FilePath {
    // FXML file path
    LOGIN("/FXML/Login.fxml"),
    MENUS("/FXML/MainMenu.fxml"),
    PROFILE("/FXML/Profile.fxml"),
    AVATAR("/FXML/Avatar.fxml"),
    SETTINGS("/FXML/Settings.fxml"),
    SCOREBOARD("/FXML/Scoreboard.fxml"),
    GAME("/FXML/Game.fxml"),
    PAUSE("/FXML/Pause.fxml"),

    // image file path for profile menu
    AVATAR1("/Images/Avatar/avatar1.png"),
    AVATAR2("/Images/Avatar/avatar2.png"),
    AVATAR3("/Images/Avatar/avatar3.png"),
    AVATAR4("/Images/Avatar/avatar4.png"),

    // image file path for game
    BUILDING("/Images/Game/building.png"),
    BUNKER("/Images/Game/bunker.png"),
    DEAD_TANK("/Images/Game/deadTank.png"),
    GRASS("/Images/Game/grass.png"),
    PLANE("/Images/Game/plane.png"),
    ROCKET("/Images/Game/rocket.png"),
    SKY("/Images/Game/sky.png"),
    TANK("/Images/Game/tank.png"),
    TREE("/Images/Game/tree.png"),
    TRUCK("/Images/Game/truck.png"),
    BACKGROUND("/Images/Game/background.png"),
    SMOKE("/Images/Game/smoke.png"),
    FIRE("/Images/Game/fire.png"),
    PLANE_EXP("/Images/Game/bunkerAndBuildingExp/1.png"),
    BLAST("/Images/Game/blast.png"),
    BONUS_CLUSTER("/Images/Game/bonusCluster.png"),
    BONUS_RADIOACTIVE("/Images/Game/bonusRadioActive.png"),
    RADIOACTIVE_BOMB("/Images/Game/radioactiveBomb.png"),
    RADIOACTIVE_BOMB_EXPLOSION("/Images/Game/radioactiveBombExp.png"),
    KILLS_NUMBER("/Images/Game/killsNumber.png"),
    SHOOTABLE_TANK("/Images/Game/shootableTank.png"),

    // media file path
    TANK_EXPLOSION("/Media/tankExplosion.wav"),
    TRUCK_EXPLOSION("/Media/truckExplosion.wav"),
    BUNKER_BUILDING_EXPLOSION("/Media/bunkerAndBuildingExp.wav"),
    MUSIC1("/Media/music1.mp3"),
    MUSIC2("/Media/music2.mp3"),
    MUSIC3("/Media/music3.mp3");

    private final String filePath;

    FilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFilePath() {
        return filePath;
    }
}
