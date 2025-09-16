package com.badlogic.guesswho.controller.state.gameSetupStates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.buttonControllers.HelpButtonController;
import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.State;
import com.badlogic.guesswho.model.userModels.UserModel;
import com.badlogic.guesswho.utils.callbacks.FirebaseUserCallback;
import com.badlogic.guesswho.view.gameSetupViews.LoginView;

public class LoginState extends State {
    private final LoginView view;
    private final HelpButtonController helpButtonController;
    private final FirebaseInterface FBI = GuessWho.instance.FBI;

    public LoginState(GameStateManager gsm) {
        super(gsm);
        this.helpButtonController = new HelpButtonController(gsm);
        this.view = new LoginView();

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpButtonController.onHelpPressed(false);
        });

        // Set input processor to the stage from the view
        Gdx.input.setInputProcessor(view.getStage());

        // Add a listener to the "Continue" button
        view.getContinueButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                handleContinuePressed();
            }
        });

    }

    /**
     * Handles the "Continue" button press and switches to the GameModeState.
     */
    private void handleContinuePressed() {
        String enteredName = view.getUsernameField().getText(); // Get the entered username from the text field
        UserModel currentUser = new UserModel();
        currentUser.setUsername(enteredName);
        GuessWho.instance.setCurrentUser(currentUser);

        if (enteredName != null && !enteredName.trim().isEmpty()) {
            FBI.readOrWriteUser(enteredName, new FirebaseUserCallback() {
                @Override
                public void onUserLoaded(UserModel user) {
                    user.setUsername(enteredName);
                    GuessWho.instance.setCurrentUser(user);
                    Gdx.app.postRunnable(() -> gsm.set(new GameModeState(gsm)));
                }

                @Override
                public void onUserCreated(UserModel user) {
                    user.setUsername(enteredName);
                    GuessWho.instance.setCurrentUser(user);
                    Gdx.app.postRunnable(() -> gsm.set(new GameModeState(gsm)));
                }

                @Override
                public void onError(Exception e) { // If there's an error, show an error message
                    System.err.println("Error: " + e.getMessage());
                    view.showErrorMessage("An error occurred. Please try again.");
                }
            });
        } else {
            view.showErrorMessage("Please enter a valid username");
        }
    }


    @Override
    public void handleInput() {
    }

    @Override
    public void update(float dt) {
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
        Gdx.input.setInputProcessor(view.getStage()); // or whatever stage you're using
    }
}
