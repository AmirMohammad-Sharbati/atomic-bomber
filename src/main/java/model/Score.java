package model;

public class Score {
    private String username;
    private int kills;
    private int accuracy;
    private static int hardship = 2;
    private int wave = 1;

    public Score(String username, int hardship) {
        this.username = username;
        Score.hardship = hardship;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public void setAccuracy(int accuracy) {
        this.accuracy = accuracy;
    }

    public void setWave(int wave) {
        this.wave = wave;
    }

    public int getKills() {
        return kills;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public int getWave() {
        return wave;
    }

    public String getUsername() {
        return username;
    }

    public int getKillsWithHardship() {
        return kills * hardship;
    }
}

