package com.badlogic.guesswho.controller.buttonControllers;

import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.leaderboardStates.LeaderboardState;


public class LeaderboardButtonController {
    private final GameStateManager gsm;

    public LeaderboardButtonController(GameStateManager gsm) {
        this.gsm = gsm;
    }

    /**
     * Handles the "Leaderboard" button press and switches to the LeaderboardState.
     */
    public void onLeaderboardPressed() {
        gsm.push(new LeaderboardState(gsm));
    }

}
