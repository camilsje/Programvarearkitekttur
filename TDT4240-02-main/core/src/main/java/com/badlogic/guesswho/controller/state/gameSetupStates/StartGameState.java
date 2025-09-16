package com.badlogic.guesswho.controller.state.gameSetupStates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.buttonControllers.HelpButtonController;
import com.badlogic.guesswho.controller.buttonControllers.LeaderboardButtonController;
import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.State;
import com.badlogic.guesswho.model.gamePlayModels.GamePinModel;
import com.badlogic.guesswho.model.userModels.UserModel;
import com.badlogic.guesswho.utils.callbacks.GamePinCallback;
import com.badlogic.guesswho.view.gameSetupViews.CreateGameView;
import com.badlogic.guesswho.view.gameSetupViews.LoginView;
import com.badlogic.guesswho.view.gameSetupViews.StartGameView;


public class StartGameState extends State {
    private final StartGameView view;
    private final CreateGameView createGameView;
    private final LeaderboardButtonController leaderboardButtonController;
    private final HelpButtonController helpButtonController;
    private final FirebaseInterface FBI = GuessWho.instance.FBI;
    private final LoginView loginView;
    private final UserModel user;
    private boolean SendQuestion;


    public StartGameState(GameStateManager gsm) {
        super(gsm);
        this.leaderboardButtonController = new LeaderboardButtonController(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.view = new StartGameView();
        this.loginView = new LoginView();
        this.user = GuessWho.instance.getCurrentUser();
        this.createGameView = new CreateGameView();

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

        // Add button listeners to handle user actions:
        view.getCreateButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                SendQuestion = true;
                // Handle "Create" button logic here.
                FBI.generateUniqueGamePin(new GamePinCallback() {
                    @Override
                    public void onPinGenerated(String gamePin) {
                        GamePinModel gamePinModel = new GamePinModel(gamePin);
                        createGameView.setGameCode(gamePin);
                        FBI.createGameSession(gamePin, user.getUsername());
                        Gdx.app.postRunnable(() -> gsm.set(new CreateGameState(gsm, gamePin, SendQuestion)));
                    }

                    @Override
                    public void onError(String error) {
                        System.out.println("Error: " + error);
                    }
                });
            }
        });

        view.getJoinButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                SendQuestion = false;
                gsm.set(new JoinGameState(gsm, SendQuestion));
            }
        });
    }

    @Override
    protected void handleInput() {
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
