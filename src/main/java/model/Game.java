package model;

import javafx.animation.Transition;
import javafx.scene.Group;

import java.util.ArrayList;

public class Game {
    private final double WIDTH = 1100;
    private final double HEIGHT = 700;
    private User user;
    private int kill;
    private int successfulShots;
    private int allShots;
    private double accuracy;
    private static int hardship = 2; // 1 for easy and 3 for hard.
    private int successfulShotsInThisWave;
    private int allShotsInThisWave;
    private int hitPoint;
    private int radioactiveBombNumber;
    private int clusterBombNumber;
    private final Group objects = new Group();
    private final ArrayList<Transition> animations = new ArrayList<>();
    private int wave = 1;
    private Score score;

    public Game(User user) {
        this.user = user;
        hitPoint = 2;

        if (user != null)
            score = new Score(user.getUsername(), hardship);
    }

    public double getWIDTH() {
        return WIDTH;
    }

    public double getHEIGHT() {
        return HEIGHT;
    }

    public Group getObjects() {
        return objects;
    }

    public ArrayList<Transition> getAnimations() {
        return animations;
    }

    public int getRadioactiveBombNumber() {
        return radioactiveBombNumber;
    }

    public void setRadioactiveBombNumber(int radioactiveBombNumber) {
        this.radioactiveBombNumber = radioactiveBombNumber;
    }

    public int getClusterBombNumber() {
        return clusterBombNumber;
    }

    public void setClusterBombNumber(int clusterBombNumber) {
        this.clusterBombNumber = clusterBombNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getKill() {
        return kill;
    }

    public void setKill(int kill) {
        this.kill = kill;
        if (score != null)
            score.setKills(kill);
    }

    public int getSuccessfulShots() {
        return successfulShots;
    }

    public void setSuccessfulShots(int successfulShots) {
        this.successfulShots = successfulShots;
    }

    public int getAllShots() {
        return allShots;
    }

    public void setAllShots(int allShots) {
        this.allShots = allShots;
    }

    public int getSuccessfulShotsInThisWave() {
        return successfulShotsInThisWave;
    }

    public void setSuccessfulShotsInThisWave(int successfulShotsInThisWave) {
        this.successfulShotsInThisWave = successfulShotsInThisWave;
    }

    public int getAllShotsInThisWave() {
        return allShotsInThisWave;
    }

    public void setAllShotsInThisWave(int allShotsInThisWave) {
        this.allShotsInThisWave = allShotsInThisWave;
    }

    public int getAccuracy() {
        if (allShots == 0)
            return 0;
        accuracy = (double) successfulShots / allShots;
        int finalAccuracy = (int) (accuracy * 100);
        if (score != null)
            score.setAccuracy(finalAccuracy);
        return finalAccuracy;
    }

    public int getAccuracyInThisWave() {
        if (allShotsInThisWave == 0)
            return 0;
        double waveAccuracy = ((double) successfulShotsInThisWave / allShotsInThisWave);
        return (int) (waveAccuracy * 100);
    }

    public int getHitPoint() {
        return hitPoint;
    }

    public void setHitPoint(int hitPoint) {
        this.hitPoint = hitPoint;
    }

    public int getWave() {
        return wave;
    }

    public void setWave(int wave) {
        this.wave = wave;
        if (score != null)
            score.setWave(wave);
    }


    public static void setHardship(int number) {
        Game.hardship = number;
    }

    public static int getHardship() {
        return hardship;
    }

    public Score getScore() {
        return score;
    }
}
