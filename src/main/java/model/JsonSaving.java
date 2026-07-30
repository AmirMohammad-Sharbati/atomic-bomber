package model;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class JsonSaving {
    private static final Gson gson = new Gson();
    private static final String USERS_FILE = "users.json";
    private static final String SCORES_FILE = "scores.json";

    public static void saveUsers(ArrayList<User> users) {
        try (FileWriter writer = new FileWriter(USERS_FILE)) {
            gson.toJson(users, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveScores(ArrayList<Score> scores) {
        try (FileWriter writer = new FileWriter(SCORES_FILE)) {
            gson.toJson(scores, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<User> loadUsers() {
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            try { // If the file does not exist, I have to create it.
                file.createNewFile();
                saveUsers(new ArrayList<>());
            } catch (IOException e) {
                e.printStackTrace();
                return new ArrayList<>();
            }
        }

        try (FileReader reader = new FileReader(USERS_FILE)) {
            Type userListType = new TypeToken<ArrayList<User>>() {
            }.getType();
            return gson.fromJson(reader, userListType);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>(); // Return an empty list if file doesn't exist or error occurs.
        }
    }

    public static ArrayList<Score> loadScores() {
        File file = new File(SCORES_FILE);
        if (!file.exists()) {
            try {
                file.createNewFile();
                saveScores(new ArrayList<>());
            } catch (IOException e) {
                e.printStackTrace();
                return new ArrayList<>();
            }
        }

        try (FileReader reader = new FileReader(SCORES_FILE)) {
            Type scoreListType = new TypeToken<ArrayList<Score>>() {
            }.getType();
            return gson.fromJson(reader, scoreListType);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
