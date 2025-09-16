package com.badlogic.guesswho.controller.buttonControllers;

import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.gameSetupStates.GameModeState;
import com.badlogic.guesswho.controller.state.gameSetupStates.LoginState;

public class HomeButtonController {
    private final GameStateManager gsm;

    public HomeButtonController(GameStateManager gsm) {
        this.gsm = gsm;
    }

   // Handles the "Home" button press and switches to the LoginState.
   public void onHomePressed() {
       gsm.push(new GameModeState(gsm));
   }



}
