package com.badlogic.guesswho.controller.buttonControllers;

import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.helpStates.HowToState;

public class HelpButtonController {
    private final GameStateManager gsm;
    public HelpButtonController(GameStateManager gsm) {
        this.gsm = gsm;
    }

    // Handles the "Help" button press and switches to the LoginState.
    public void onHelpPressed(boolean inGame) {;
        gsm.push(new HowToState(gsm, inGame));
    }


}
