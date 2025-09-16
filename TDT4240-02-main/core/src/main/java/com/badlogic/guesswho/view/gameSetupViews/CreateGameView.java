package com.badlogic.guesswho.view.gameSetupViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.utils.ui.ButtonUtils;
import com.badlogic.guesswho.utils.ui.FontUtils;
import com.badlogic.guesswho.view.buttonViews.HelpButtonView;
import com.badlogic.guesswho.view.buttonViews.LeaderboardButtonView;

public class CreateGameView {
    private final Stage stage;
    private final SpriteBatch sb;
    private final Texture logo;
    private final Texture title;
    private final BitmapFont font;
    private final BitmapFont bigBoldFont;

    private final CheckBox sharedPinCheckBox;

    private final Label gameCodeLabel;
    private final Texture checkboxOffTexture;
    private final Texture checkboxOnTexture;
    private final TextButton startButton;
    private LeaderboardButtonView leaderboardButtonView;

    private HelpButtonView helpButtonView;

        public CreateGameView() {
            this.sb = new SpriteBatch();
            this.stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
            Gdx.input.setInputProcessor(stage);

            this.logo = new Texture("Logo/logo.png");
            this.title = new Texture("SubTitles/createdGamePin.png");
            this.font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 45);
            this.bigBoldFont = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 100);

            this.checkboxOffTexture = new Texture("Buttons/checkBoxOutlineBlank.png");
            this.checkboxOnTexture = new Texture("Buttons/checkBox.png");

            this.leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
            this.helpButtonView = new HelpButtonView();

            this.sharedPinCheckBox = createSharedPinCheckBox();
            this.gameCodeLabel = createGameCodeLabel();

            this.startButton = createStartButton();
            addActorsToStage();
        }

    /**
     * Creates the checkbox for sharing the game pin
     * @return CheckBox for sharing the game pin
     */
    private CheckBox createSharedPinCheckBox() {
        CheckBox.CheckBoxStyle cbStyle = new CheckBox.CheckBoxStyle();
        cbStyle.checkboxOff = new TextureRegionDrawable(new TextureRegion(checkboxOffTexture));
        cbStyle.checkboxOn = new TextureRegionDrawable(new TextureRegion(checkboxOnTexture));
        cbStyle.font = font;
        cbStyle.fontColor = Color.BLACK;

        cbStyle.checkboxOff.setMinWidth(80);
        cbStyle.checkboxOff.setMinHeight(80);
        cbStyle.checkboxOn.setMinWidth(80);
        cbStyle.checkboxOn.setMinHeight(80);

        CheckBox checkBox = new CheckBox(" I have shared my game pin\n with my friend", cbStyle);
        float cbWidth = GuessWho.WIDTH;
        float cbHeight = cbWidth * (55f / 295f);
        float cbX = (GuessWho.WIDTH - cbWidth) / 2f;
        float cbY = GuessWho.HEIGHT * 0.355f;
        checkBox.setSize(cbWidth, cbHeight);
        checkBox.setPosition(cbX, cbY);

        return checkBox;
    }

    /**
     * Creates the start button
     * @return TextButton for the start button
     */
    private TextButton createStartButton() {
        TextButton button = ButtonUtils.createTextButton(
            "",
            "Buttons/startGame.png",
            "ButtonsClicked/startGame.png",
            "Buttons/startGameGreyedOut.png",
            font
        );

        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.28f;

        button.setSize(buttonWidth, buttonHeight);
        button.setPosition(buttonX, buttonY);
        button.setDisabled(true);

        return button;
    }

    /**
     * Creates the game code label
     * @return Label for the game code
     */
    private Label createGameCodeLabel() {
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = bigBoldFont;
        labelStyle.fontColor = Color.BLACK;

        Label label = new Label("Loading...", labelStyle);
        label.setPosition(GuessWho.WIDTH / 2f, GuessWho.HEIGHT * 0.475f, Align.center);
        label.setAlignment(Align.center);

        return label;
    }

    /**
     * Adds the actors to the stage
     */
    private void addActorsToStage() {
        stage.addActor(sharedPinCheckBox);
        stage.addActor(startButton);
        stage.addActor(gameCodeLabel);
    }

    /**
     * Enables or disables the start button
     * @param enable boolean to enable or disable the start button
     */
    public void enableStartButton(boolean enable) {
        startButton.setDisabled(!enable);
    }

    /**
     * Sets the game code label text
     * @param code String to set the game code label text
     */
    public void setGameCode(String code) {
        gameCodeLabel.setText(code);
    }

    /**
     * Gets the game code
     * @return String for the game code  text
     */
    public String getGameCode() {
        return gameCodeLabel.getText().toString();
    }

    public void render() {
        sb.begin();
        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);

        // Render logo and title at the top
        float logoSize = GuessWho.WIDTH * 0.75f;
        float logoX = (GuessWho.WIDTH - logoSize) / 2f;
        float logoY = GuessWho.HEIGHT * 0.6f;
        sb.draw(logo, logoX, logoY, logoSize, logoSize);

        float titleWidth = GuessWho.WIDTH * 0.9f;
        float titleHeight = titleWidth * (178f / 1494f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.53f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
        sb.end();

        stage.draw();
        gameCodeLabel.invalidate();
    }

    public void update(float dt) {
        stage.act(dt);
    }

    public void dispose() {
        logo.dispose();
        title.dispose();
        checkboxOffTexture.dispose();
        checkboxOnTexture.dispose();
        font.dispose();
        stage.dispose();
    }

    /**
     * Gets the shared pin checkbox
     * @return CheckBox for sharing the game pin
     */
    public CheckBox getSharedPinCheckBox() {
        return sharedPinCheckBox;
    }

    /**
     * Gets the start button
     * @return TextButton for the start button
     */
    public TextButton getStartButton() {
        return startButton;
    }

    /**
     * Gets the stage
     * @return Stage for the create game view
     */
    public Stage getStage() {
        return stage;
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

