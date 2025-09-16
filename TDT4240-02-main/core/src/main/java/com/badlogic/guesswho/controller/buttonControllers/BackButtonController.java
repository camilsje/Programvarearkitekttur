package com.badlogic.guesswho.controller.buttonControllers;

import com.badlogic.guesswho.controller.state.GameStateManager;

public class BackButtonController {
    private final GameStateManager gsm;

    public BackButtonController(GameStateManager gsm) {
        this.gsm = gsm;
    }

    /**
     * Handles the back button press event.
     */
    public void onBackButtonPressed() {
        if (gsm != null) {
            gsm.pop();
        }
    }
}
