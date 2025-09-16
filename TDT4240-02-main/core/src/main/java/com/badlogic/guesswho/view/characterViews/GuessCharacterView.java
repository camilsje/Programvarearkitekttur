package com.badlogic.guesswho.view.characterViews;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.characterModels.CharacterGridModel;
import com.badlogic.guesswho.view.buttonViews.BackButtonView;
import com.badlogic.guesswho.view.popUpViews.PopUpView;
import com.badlogic.guesswho.utils.ui.FontUtils;

public class GuessCharacterView extends AbstractCharacterView {

    private final Texture title;
    private final Label subtitleLabel;
    private final PopUpView popupView;
    private final BackButtonView backButtonView;
    private final BitmapFont subtitleFont;
    private final CharacterGridModel characterGridModel;

    /**
     * Constructor for GuessCharacterView
     * @param gamePin Game pin for the game
     */
    public GuessCharacterView(String gamePin) {
        super();

        characterGridModel = new CharacterGridModel(false, gamePin);
        backButtonView = new BackButtonView();
        popupView = new PopUpView();
        title = new Texture("SubTitles/Guess.png");

        subtitleFont = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 55);
        chooseButton = createChooseButton(
            "Buttons/ConfirmGuess.png",
            "ButtonsClicked/ConfirmGuess.png",
            "Buttons/GuessGray.png"
        );

        subtitleLabel = createSubtitleLabel(subtitleFont, "Scroll to choose a character:");
        scrollContainer = createScrollableCharacterList(characterGridModel.getAllCharacters());

        addActorsToStage();
        popupView.addToStage(stage);
    }

    /**
     * Adds actors to the stage.
     * Called inside the constructor.
     */
    private void addActorsToStage() {
        stage.addActor(chooseButton);
        stage.addActor(subtitleLabel);
        stage.addActor(scrollContainer);
    }

    /**
     * Renders the view.
     */
    public void render() {
        renderTitle();
        renderStage();
    }

    /**
     * Renders the title.
     */
    private void renderTitle() {
        sb.begin();
        backButtonView.render(sb);

        float titleWidth = GuessWho.WIDTH * 0.85f;
        float titleHeight = GuessWho.HEIGHT * 0.065f;
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.85f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        sb.end();
    }

    /**
     * Renders the pop-up if the player makes an incorrect guess
     */
    private void renderStage() {
        stage.act(com.badlogic.gdx.Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    @Override
    public void dispose() {
        super.dispose();
        title.dispose();
        subtitleFont.dispose();
    }

    /**
     * Returns the border texture path, choose button, back button and popup view.
     * @return border texture path and choose button and back button and popup view
     */
    @Override
    protected String getBorderTexturePath() {
        return "Characters/GuessBorder.png";
    }

    public TextButton getButton() {
        return chooseButton;
    }

    public BackButtonView getBackButtonView() {
        return backButtonView;
    }

    public PopUpView getPopupView() {
        return popupView;
    }
}

