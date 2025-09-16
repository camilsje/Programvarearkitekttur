package com.badlogic.guesswho.controller.state.gameSetupStates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.buttonControllers.HelpButtonController;
import com.badlogic.guesswho.controller.buttonControllers.LeaderboardButtonController;
import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.State;
import com.badlogic.guesswho.controller.state.gamePlayStates.SingleplayerState;
import com.badlogic.guesswho.view.gameSetupViews.GameModeView;

public class GameModeState extends State {


    private final GameModeView view;

    private final LeaderboardButtonController leaderboardButtonController;

    private final HelpButtonController helpButtonController;

    public GameModeState(GameStateManager gsm) {
        super(gsm);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.view = new GameModeView();

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpButtonController.onHelpPressed(false);
        });

        // Handles the "Leaderboard" button press and switches to the LeaderboardState.
        view.getLeaderboardButtonView().setClickListener(() -> {
            leaderboardButtonController.onLeaderboardPressed();
        });


        // Let the stage handle input events
        Gdx.input.setInputProcessor(view.getStage());

        // Handle multiplayer button press
        view.getMultiButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                gsm.set(new StartGameState(gsm));
            }
        });

        // Handle singleplayer button press
        view.getSingleButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                GuessWho.instance.setPlayer(null);
                gsm.set(new SingleplayerState(gsm));
            }
        });
    }

    @Override
    public void handleInput() {
        if (Gdx.input.justTouched()) {
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);
        }
    }

    @Override
    public void update(float dt) {
        handleInput();
        view.update(dt);
    }

    @Override
    public void render(SpriteBatch sb) {
        view.render();
    }


    @Override
    public void dispose() {
        view.dispose();
    }

    @Override
    public void resume() {
        Gdx.input.setInputProcessor(view.getStage());
    }
}
