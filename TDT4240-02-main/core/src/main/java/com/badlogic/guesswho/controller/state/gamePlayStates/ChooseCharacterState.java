package com.badlogic.guesswho.controller.state.gamePlayStates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.buttonControllers.HelpButtonController;
import com.badlogic.guesswho.controller.buttonControllers.HomeButtonController;

import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.State;
import com.badlogic.guesswho.model.characterModels.CharacterModel;
import com.badlogic.guesswho.model.userModels.UserModel;
import com.badlogic.guesswho.view.characterViews.ChooseCharacterView;


public class ChooseCharacterState extends State {

    private final ChooseCharacterView view;
    private final HelpButtonController helpController;
    private final FirebaseInterface FBI = GuessWho.instance.FBI;
    private final UserModel user;
    private final boolean SendQuestion;

    public ChooseCharacterState(GameStateManager gsm, String gamePin, boolean SendQuestion) {
        super(gsm);
        this.SendQuestion = SendQuestion;
        this.view = new ChooseCharacterView(gamePin);
        this.helpController = new HelpButtonController(gsm);
        this.user = GuessWho.instance.getCurrentUser();

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed(true);
        });

        // Handles the selected character for the opponent to guess
        view.getButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                CharacterModel chosenCharacter = view.getSelectedCharacter();
                if (chosenCharacter != null) {
                    String selectedCharacterName = chosenCharacter.getName();

                    // Save the selected character to Firebase
                    FBI.saveSelectedCharacter(gamePin, user.getUsername(), selectedCharacterName);
                    GuessWho.instance.setChosenCharacter(chosenCharacter);
                    Gdx.app.postRunnable(() -> gsm.set(new MultiPlayerState(gsm, SendQuestion, gamePin)));
                }
            }
        });
    }

    @Override
    protected void handleInput() {
    }

    @Override
    public void update(float dt) {
        handleInput();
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
