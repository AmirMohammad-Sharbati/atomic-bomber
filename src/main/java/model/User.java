package model;

import java.util.ArrayList;

public class User {
    private static ArrayList<User> users;
    private static User loggedInUser;
    private String username;
    private String password;
    private String avatarImagePath;
    private int musicNumber = 1;

    public User(String username, String password, String avatarImagePath) {
        this.username = username;
        this.password = password;
        this.avatarImagePath = avatarImagePath;
        users.add(this);
    }

    public static void saveUsers() {
        JsonSaving.saveUsers(users);
    }

    public static void loadUsers() {
        users = JsonSaving.loadUsers();
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getAvatarImagePath() {
        return avatarImagePath;
    }

    public void setAvatarImage(String avatarImagePath) {
        this.avatarImagePath = avatarImagePath;
    }

    public static User getLoggedInUser() {
        return loggedInUser;
    }

    public static void setLoggedInUser(User loggedInUser) {
        User.loggedInUser = loggedInUser;
    }

    public static ArrayList<User> getUsers() {
        return users;
    }

    public int getMusicNumber() {
        return musicNumber;
    }

    public void setMusicNumber(int musicNumber) {
        this.musicNumber = musicNumber;
    }

    public static User getUserByUsername(String username) {
        for (User user : users)
            if (user.username.equals(username))
                return user;
        return null;
    }

    public static boolean isExistUser(String username) {
        for (User user : users) {
            if (user.username.equals(username))
                return true;
        }
        return false;
    }

    public void deleteAccount() {
        users.remove(this);
        loggedInUser = null;
    }
}
