package com.badlogic.guesswho.controller.state.gamePlayStates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.guesswho.controller.buttonControllers.BackButtonController;
import com.badlogic.guesswho.controller.buttonControllers.HomeButtonController;
import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.State;
import com.badlogic.guesswho.model.characterModels.CharacterModel;
import com.badlogic.guesswho.view.characterViews.GuessCharacterView;

public class GuessCharacterState  extends State {
    private final GuessCharacterView view;
    private final HomeButtonController homeController;
    private final BackButtonController backController;

    private final CharacterModel character;;

    public GuessCharacterState(GameStateManager gsm, String gamePin, CharacterModel character) {
        super(gsm);
        this.view = new GuessCharacterView(gamePin);
        this.backController = new BackButtonController(gsm);
        this.homeController = new HomeButtonController(gsm);
        this.character = character;

        // Handles the "Back" button press.
        view.getBackButtonView().setClickListener(backController::onBackButtonPressed);

        // Handles the guess button is pressed and checks if the character is correct or not
        view.getButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (view.getSelectedCharacter().getName().equals(character.getName())) {
                    gsm.set(new EndGameState(gsm, true , character));
                } else {
                    view.getPopupView().showPopup("You guessed the wrong character", false,3f);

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
