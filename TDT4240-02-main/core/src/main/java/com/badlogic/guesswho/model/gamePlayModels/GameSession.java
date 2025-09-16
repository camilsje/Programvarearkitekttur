package com.badlogic.guesswho.model.gamePlayModels;

import java.util.HashMap;
import java.util.Map;

public class GameSession {
    public String gamePin;
    public Map<String, String> players;
    public Map<String, String> characters;
    public String winner;
    private String question;
    private String turn;

    public GameSession() {}

    public GameSession(String creatorUsername) {
        this.players = new HashMap<>();
        this.players.put("Player1", creatorUsername);
        this.characters = new HashMap<>();
        this.winner = null;
        this.turn = "Player1";

    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getQuestion() {
        return question;
    }

    public void toggleTurn() {
        this.turn = this.turn.equals("Player1") ? "Player2" : "Player1";
    }

    public String getTurn() {
        return turn;
    }
}
