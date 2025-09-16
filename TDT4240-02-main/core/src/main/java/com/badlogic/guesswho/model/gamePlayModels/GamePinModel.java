package com.badlogic.guesswho.model.gamePlayModels;

public class GamePinModel {
    private String gamePin;

    public GamePinModel() {
    }

    public GamePinModel(String gamePin) {
        this.gamePin = gamePin;
    }

    /**
     * Getter for gamePin.
     * @return The game pin.
     */
    public String getGamePin() {
        return gamePin;
    }


    /**
     * Setter for gamePin.
     * @param gamePin The new game pin.
     */

    public void setGamePin(String gamePin) {
        this.gamePin = gamePin;
    }
}

