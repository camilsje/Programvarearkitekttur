package com.badlogic.guesswho.view.gameSetupViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.utils.ui.ButtonUtils;
import com.badlogic.guesswho.utils.ui.FontUtils;
import com.badlogic.guesswho.utils.ui.TypeFieldUtils;
import com.badlogic.guesswho.view.buttonViews.HelpButtonView;
import com.badlogic.guesswho.view.buttonViews.LeaderboardButtonView;

public class JoinGameView {

    private final Stage stage;
    private final SpriteBatch sb;
    private final Texture logo;
    private final Texture title;
    private final BitmapFont font;

    private final TextField gameCodeField;
    private final TextButton joinButton;
    private Label errorMessageLabel;

    private final LeaderboardButtonView leaderboardButtonView;
    private final HelpButtonView helpButtonView;

    public JoinGameView() {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        helpButtonView = new HelpButtonView();

        logo = new Texture("Logo/logo.png");
        title = new Texture("SubTitles/gamePin.png");

        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 55);

        gameCodeField = createGameCodeField();
        joinButton = createJoinButton();

        addActorsToStage();
    }

    /**
     * Creates the game code field
     * @return TextField for the game code field (in the middle)
     */
    private TextField createGameCodeField() {
        Texture textFieldBg = new Texture("Fields/Username.png");

        float textFieldWidth = GuessWho.WIDTH * 0.85f;
        float textFieldHeight = textFieldWidth * (55f / 295f);
        float textFieldX = (GuessWho.WIDTH - textFieldWidth) / 2f;
        float textFieldY = GuessWho.HEIGHT * 0.38f;

        return TypeFieldUtils.createStyledTextField(
            "Enter your game code...",
            font,
            textFieldBg,
            textFieldWidth,
            textFieldHeight,
            textFieldX,
            textFieldY
        );
    }

    /**
     * Creates the join button (at the bottom)
     * @return TextButton for the join button
     */
    private TextButton createJoinButton() {
        TextButton button = ButtonUtils.createTextButton(
            "",
            "Buttons/joinThisGame.png",
            "ButtonsClicked/joinThisGame.png",
            null,
            font
        );

        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.28f;

        button.setSize(buttonWidth, buttonHeight);
        button.setPosition(buttonX, buttonY);
        return button;
    }

    /**
     * Adds the actors to the stage
     */
    private void addActorsToStage() {
        stage.addActor(gameCodeField);
        stage.addActor(joinButton);
    }

    /**
     * Renders the buttons, logo and title
     */
    public void render() {
        sb.begin();
        renderButton();
        renderLogo();
        renderTitle();
        sb.end();

        stage.draw();
    }

    /**
     * Renders the utility buttons (in navbar)
     */
    private void renderButton() {
        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);
    }

    /**
     * Renders the guess who logo (at the top)
     */
    private void renderLogo() {
        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);
    }

    /**
     * Renders the title (under logo)
     */
    private void renderTitle() {
        float titleWidth = GuessWho.WIDTH * 0.875f;
        float titleHeight = titleWidth * (41f / 719f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.475f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
    }

    public void update(float dt) {
        stage.act(dt);
    }

    /**
     * Shows an error message (in red) below the join button (if the game code do not exist
     * @param text The text to show in the error message
     */
    public void showErrorMessage(String text) {
        if (errorMessageLabel != null) {
            stage.getActors().removeValue(errorMessageLabel, true);
        }

        Label.LabelStyle errorLabelStyle = new Label.LabelStyle();
        errorLabelStyle.font = font;
        errorLabelStyle.fontColor = Color.RED;

        errorMessageLabel = new Label(text, errorLabelStyle);
        errorMessageLabel.setAlignment(Align.center);

        float buttonY = joinButton.getY();
        float buttonHeight = joinButton.getHeight();
        float errorX = (GuessWho.WIDTH - errorMessageLabel.getWidth()) / 2f;
        float errorY = buttonY - buttonHeight * 1.1f;

        errorMessageLabel.setPosition(errorX, errorY);
        stage.addActor(errorMessageLabel);
    }


    public void hideErrorMessage() {
        if (errorMessageLabel != null) {
            stage.getActors().removeValue(errorMessageLabel, true);
            errorMessageLabel = null;
        }
    }

    public void dispose() {
        logo.dispose();
        title.dispose();
        font.dispose();
        stage.dispose();
    }

    /**
     * Gets the leaderboard button view
     * @return LeaderboardButtonView for the leaderboard button
     */
    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    /**
     * Gets the help button view
     * @return HelpButtonView for the help button
     */
    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    /**
     * Gets the stage
     * @return Stage for the stage
     */
    public Stage getStage() {
        return stage;
    }

    /**
     * Gets the game code field
     * @return TextField for the game code field
     */
    public TextField getGameCodeField() {
        return gameCodeField;
    }

    /**
     * Gets the join button
     * @return TextButton for the join button
     */
    public TextButton getJoinButton() {
        return joinButton;
    }
}
