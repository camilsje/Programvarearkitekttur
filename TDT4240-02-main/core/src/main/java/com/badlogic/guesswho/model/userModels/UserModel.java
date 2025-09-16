package com.badlogic.guesswho.model.userModels;

import com.badlogic.guesswho.GuessWho;

public class UserModel {

    public String username;

    public int score;

    public UserModel() {
    }

    public UserModel(String username, int score) {
        this.username = username;
        this.score = score;
    }

    public UserModel(String username) {
        this.username = username;
    }

    /**
     * Getter for the username and score
     * @return username and score
     */

    public String getUsername() {
        return username;
    }

    public int getScore() {
        return score;
    }

    /**
     * Setter for the username
     * @param username username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Setter for the score
     * @param username user to update score for
     */
    public void incrementScore(String username) {
        this.score += 1;
        GuessWho.instance.FBI.updateUserScore(this.username, this.score);
    }
}
