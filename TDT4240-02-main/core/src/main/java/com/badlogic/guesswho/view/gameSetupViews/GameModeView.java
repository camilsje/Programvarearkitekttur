package com.badlogic.guesswho.view.gameSetupViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.utils.ui.ButtonUtils;
import com.badlogic.guesswho.view.buttonViews.HelpButtonView;
import com.badlogic.guesswho.view.buttonViews.LeaderboardButtonView;

public class GameModeView {

    private final Stage stage;
    private final SpriteBatch sb;
    private final Texture logo;
    private final Texture title;

    private final BitmapFont font;
    private final TextButton multiButton;
    private final TextButton singleButton;

    private final LeaderboardButtonView leaderboardButtonView;
    private final HelpButtonView helpButtonView;

    public GameModeView() {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        helpButtonView = new HelpButtonView();

        logo = new Texture("Logo/logo.png");
        title = new Texture("SubTitles/ChooseGamemode.png");
        font = createFont();

        multiButton = createMultiplayerButton();
        singleButton = createSingleplayerButton();

        addButtonsToStage();
    }

    private BitmapFont createFont() {
        BitmapFont f = new BitmapFont();
        f.getData().setScale(2f);
        return f;
    }

    /**
     * Creates the multiplayer button
     * @return TextButton for the multiplayer button
     */
    private TextButton createMultiplayerButton() {
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;

        TextButton button = ButtonUtils.createTextButton(
            "",
            "Buttons/Multiplayer.png",
            "ButtonsClicked/MultiplayerClicked.png",
            null,
            font
        );
        button.setSize(buttonWidth, buttonHeight);
        button.setPosition(buttonX, GuessWho.HEIGHT * 0.38f);
        return button;
    }

    /**
     * Creates the singleplayer button
     * @return TextButton for the singleplayer button
     */
    private TextButton createSingleplayerButton() {
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;

        TextButton button = ButtonUtils.createTextButton(
            "",
            "Buttons/Singleplayer.png",
            "ButtonsClicked/SingleplayerClicked.png",
            null,
            font
        );
        button.setSize(buttonWidth, buttonHeight);
        button.setPosition(buttonX, GuessWho.HEIGHT * 0.28f);
        return button;
    }

    /**
     * Adds the buttons to the stage
     */
    private void addButtonsToStage() {
        stage.addActor(multiButton);
        stage.addActor(singleButton);
    }

    /**
     * Renders the buttons, logo and title
     */
    public void render() {
        sb.begin();
        renderButtons();
        renderLogo();
        renderTitle();
        sb.end();

        stage.draw();
    }

    /**
     * Renders the utility buttons
     */
    private void renderButtons() {
        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);
    }

    /**
     * render guess who logo
     */
    private void renderLogo() {
        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);
    }

    /**
     * Renders the title
     */
    private void renderTitle() {
        float titleWidth = GuessWho.WIDTH * 0.80f;
        float titleHeight = titleWidth * (81f / 1115f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.48f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
    }

    public void update(float dt) {
        stage.act(dt);
    }

    public void dispose() {
        logo.dispose();
        title.dispose();
        font.dispose();
        stage.dispose();
    }

    public Stage getStage() {
        return stage;
    }

    /**
     * Gets the multiplayer button
     * @return TextButton for the multiplayer button
     */
    public TextButton getMultiButton() {
        return multiButton;
    }

    /**
     * Gets the singleplayer button
     * @return TextButton for the singleplayer button
     */
    public TextButton getSingleButton() {
        return singleButton;
    }

    /**
     * Gets the leaderboard button view
     * @return LeaderboardButtonView for the leaderboard button view
     */
    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    /**
     * Gets the help button view
     * @return HelpButtonView for the help button view
     */
    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }
}
