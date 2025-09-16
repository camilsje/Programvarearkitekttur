package com.badlogic.guesswho.view.characterViews;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.characterModels.CharacterGridModel;
import com.badlogic.guesswho.utils.ui.FontUtils;
import com.badlogic.guesswho.view.buttonViews.HelpButtonView;

public class ChooseCharacterView extends AbstractCharacterView {

    private final Texture title;
    private final Label subtitleLabel;
    private final Table scrollContainer;

    private final HelpButtonView helpButtonView;

    private final BitmapFont subtitleFont;
    private final CharacterGridModel characterGridModel;


    public ChooseCharacterView(String gamePin) {
        super();

        title = new Texture("SubTitles/ChooseCharacterTitle.png");

        subtitleFont = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 55);

        characterGridModel = new CharacterGridModel(false, gamePin);
        helpButtonView = new HelpButtonView();

        chooseButton = createChooseButton(
            "Buttons/Choose.png",
            "ButtonsClicked/ChooseClicked.png",
            "Buttons/ChooseGray.png"
        );
        subtitleLabel = createSubtitleLabel(subtitleFont, "Scroll to choose a character:");
        scrollContainer = createScrollableCharacterList(characterGridModel.getAllCharacters());

        addActorsToStage();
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
     * With help from the abstract class.
     */
    public void render() {
        sb.begin();
        helpButtonView.render(sb);

        float titleWidth = GuessWho.WIDTH * 0.95f;
        float titleHeight = GuessWho.HEIGHT * 0.1f;
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.82f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);

        sb.end();

        stage.act(com.badlogic.gdx.Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    /**
     * Returns the choose button, help button and border
     * @return choose button, help button and border
     */
    public TextButton getButton() {
        return chooseButton;
    }


    /**
     * Returns the help button
     * @return help button
     */
    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }


    /**
     * Returns the border texture path
     * @return border texture path
     */
    @Override
    protected String getBorderTexturePath() {
        return "Characters/Border.png";
    }

    @Override
    public void dispose() {
        super.dispose();
        title.dispose();
        subtitleFont.dispose();
    }
}
