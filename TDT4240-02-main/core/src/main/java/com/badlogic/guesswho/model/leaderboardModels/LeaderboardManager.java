package com.badlogic.guesswho.model.leaderboardModels;

import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.model.userModels.UserModel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

public class LeaderboardManager {

    private final FirebaseInterface firebase;

    public LeaderboardManager(FirebaseInterface firebase) {
        this.firebase = firebase;
    }

    /**
     * Gets the top N users from a list of users.
     * @param users The list of users.
     * @param n The number of top users to get.
     * @return A list of the top N users.
     */
    public static List<UserModel> getTopNFrom(List<UserModel> users, int n) {
        List<UserModel> sorted = new ArrayList<>(users);
        sorted.sort(Comparator.comparingInt(UserModel::getScore).reversed());
        return sorted.subList(0, Math.min(n, sorted.size()));
    }

}
