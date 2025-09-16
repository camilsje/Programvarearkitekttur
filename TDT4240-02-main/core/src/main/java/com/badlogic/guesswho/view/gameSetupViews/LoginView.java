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

public class LoginView {

    private final Stage stage;
    private final SpriteBatch sb;
    private final Texture logo;
    private final Texture title;

    private final BitmapFont font;
    private final TextField usernameField;
    private final TextButton continueButton;
    private final HelpButtonView helpButtonView;

    private Label errorMessageLabel;

    public LoginView() {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        helpButtonView = new HelpButtonView();

        logo = new Texture("Logo/logo.png");
        title = new Texture("Titles/EnterUsername.png");

        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 55);

        usernameField = createUsernameField();
        continueButton = createContinueButton();

        addActorsToStage();
    }

    /**
     * Creates the username field. Uses createStyledTextField from TypeFieldUtils
     * @return TextField for the username field
     */
    private TextField createUsernameField() {
        Texture textFieldBg = new Texture("Fields/Username.png");

        float textFieldWidth = GuessWho.WIDTH * 0.85f;
        float textFieldHeight = textFieldWidth * (55f / 295f);
        float textFieldX = (GuessWho.WIDTH - textFieldWidth) / 2f;
        float textFieldY = GuessWho.HEIGHT * 0.38f;

        return TypeFieldUtils.createStyledTextField(
            "Enter a username here...",
            font,
            textFieldBg,
            textFieldWidth,
            textFieldHeight,
            textFieldX,
            textFieldY
        );
    }


    /**
     * Creates the continue button
     * @return TextButton for the continue button
     */
    private TextButton createContinueButton() {
        TextButton button = ButtonUtils.createTextButton(
            "",
            "Buttons/Continue.png",
            "ButtonsClicked/ContinueClicked.png",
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
        stage.addActor(usernameField);
        stage.addActor(continueButton);
    }

    /**
     * Renders the buttons, logo and title
     */
    public void render() {
        sb.begin();
        renderHelpButton();
        renderLogo();
        renderTitle();
        sb.end();

        stage.draw();
    }

    /**
     * Renders the help button (in navbar)
     */
    private void renderHelpButton() {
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
        float titleWidth = GuessWho.WIDTH * 0.60f;
        float titleHeight = titleWidth * (50f / 270f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.475f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
    }

    public void update(float dt) {
        stage.act(dt);
    }

    public void showErrorMessage(String text) {
        if (errorMessageLabel != null) {
            stage.getActors().removeValue(errorMessageLabel, true);
        }

        Label.LabelStyle errorLabelStyle = new Label.LabelStyle();
        errorLabelStyle.font = font;
        errorLabelStyle.fontColor = Color.RED;

        errorMessageLabel = new Label(text, errorLabelStyle);
        errorMessageLabel.setAlignment(Align.center);

        float buttonY = continueButton.getY();
        float buttonHeight = continueButton.getHeight();
        float errorX = (GuessWho.WIDTH - errorMessageLabel.getWidth()) / 2f;
        float errorY = buttonY - buttonHeight * 0.7f;

        errorMessageLabel.setPosition(errorX, errorY);
        stage.addActor(errorMessageLabel);
    }


    public void dispose() {
        logo.dispose();
        title.dispose();
        font.dispose();
        stage.dispose();
    }

    /**
     * Gets the help button, stage, username field and continue button
     * @return HelpButtonView for the help button
     */
    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public Stage getStage() {
        return stage;
    }

    public TextField getUsernameField() {
        return usernameField;
    }

    public TextButton getContinueButton() {
        return continueButton;
    }
}
