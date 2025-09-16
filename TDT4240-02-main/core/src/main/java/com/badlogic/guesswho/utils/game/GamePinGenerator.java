package com.badlogic.guesswho.utils.game;

import java.security.SecureRandom;

public class GamePinGenerator {
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyz0123456789";
    private static final int PIN_LENGTH = 6;
    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * Generates a random game pin.
     * @return A random game pin
     */
    public static String generateGamePin() {
        StringBuilder pin = new StringBuilder(PIN_LENGTH);
        for (int i = 0; i < PIN_LENGTH; i++) {
            pin.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
        }
        return pin.toString();
    }
}
