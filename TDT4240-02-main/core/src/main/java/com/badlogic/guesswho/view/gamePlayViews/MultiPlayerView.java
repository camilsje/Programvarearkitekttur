package com.badlogic.guesswho.view.gamePlayViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.characterModels.CharacterGridModel;
import com.badlogic.guesswho.utils.ui.ButtonUtils;
import com.badlogic.guesswho.utils.ui.FontUtils;
import com.badlogic.guesswho.utils.ui.TypeFieldUtils;
import com.badlogic.guesswho.view.characterViews.CharacterBoardGrid;
import com.badlogic.guesswho.view.popUpViews.PopUpView;
import com.badlogic.guesswho.view.buttonViews.HelpButtonView;
import com.badlogic.guesswho.view.buttonViews.QuitButtonView;

public class MultiPlayerView {
    private final ImageButton sendButton;
    private final ImageButton yesButton;
    private final ImageButton noButton;
    private final ImageButton turnDoneButton;
    private final Texture grid;
    private final Texture title;
    private final Texture typeField;
    private final ImageButton guessButton;
    private final BitmapFont font;
    private final CharacterGridModel characterGridModel;
    private final CharacterBoardGrid characterBoardGrid;
    private final ShapeRenderer shapeRenderer;
    private final Stage stage;
    private final SpriteBatch sb;
    private HelpButtonView helpButtonView;
    private QuitButtonView quitButtonView;
    private Role role;
    private final FirebaseInterface FBI = GuessWho.instance.FBI;
    private TextField textField;
    private TextField questionFieldTextField;
    private final PopUpView popUpView;
    public enum Role {
        SENDER,
        RECEIVER
    }

    public MultiPlayerView(Role role, String gamePin) {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        grid = new Texture("GameFeatures/GridView.png");

        title = new Texture("SubTitles/TypeYourQuestion.png");

        sendButton = ButtonUtils.createImageButton("Buttons/Send.png", "ButtonsClicked/Send.png");
        yesButton = ButtonUtils.createImageButton("Buttons/YesButton.png", "ButtonsClicked/YesButton.png");
        noButton = ButtonUtils.createImageButton("Buttons/NoButton.png", "ButtonsClicked/NoButton.png");
        turnDoneButton = ButtonUtils.createImageButton("Buttons/TurnDone.png", "ButtonsClicked/TurnDone.png");
        guessButton = ButtonUtils.createImageButton("Buttons/GuessCharacter.png", "ButtonsClicked/GuessCharacter.png");

        typeField = new Texture("GameFeatures/TypeField.png");

        shapeRenderer = new ShapeRenderer();
        helpButtonView = new HelpButtonView();
        quitButtonView = new QuitButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        popUpView = new PopUpView();

        popUpView.addToStage(stage);

        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 50);
        characterGridModel = new CharacterGridModel(true, gamePin);
        characterBoardGrid = new CharacterBoardGrid(characterGridModel.getAllCharacters(), true);
        characterBoardGrid.setBottomCharacterCard(GuessWho.instance.getChosenCharacter());
    }

    /**
     * Creates the UI for the receiver with a question field and yes/no buttons for answering the question. U
     * Position and size the buttons
     */
    private void receiverUI() {
        float scaleFactor = 0.9f;

        // Create the question field
        float typeFieldWidth = GuessWho.WIDTH * 0.85f * scaleFactor;
        float typeFieldHeight = typeFieldWidth * (10f / 60f);
        float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
        float typeFieldY = GuessWho.HEIGHT - typeFieldHeight - 180f;

        if (questionFieldTextField == null) {
            questionFieldTextField = TypeFieldUtils.createStyledTextField("Wait for question...", font, typeField, typeFieldWidth, typeFieldHeight, typeFieldX, typeFieldY);
            questionFieldTextField.setDisabled(true);
        }

        // Create the yes/no buttons
        float buttonWidth = GuessWho.WIDTH * 0.40f * scaleFactor;
        float buttonHeight = buttonWidth * (39f / 92f);
        float spacing = GuessWho.WIDTH * 0.05f * scaleFactor;

        float yesButtonX = (GuessWho.WIDTH / 2f) - buttonWidth - (spacing / 2f);
        float noButtonX = (GuessWho.WIDTH / 2f) + (spacing / 2f);
        float buttonY = typeFieldY - buttonHeight - 60f;

        yesButton.setSize(buttonWidth, buttonHeight);
        yesButton.setPosition(yesButtonX, buttonY);

        noButton.setSize(buttonWidth, buttonHeight);
        noButton.setPosition(noButtonX, buttonY);
    }

    /**
     * Creates the UI for the sender with a text field, send button for sending the question, and a done with turn button
     * Position and size the buttons
     */
    private void senderUI() {
        float scaleFactor = 0.9f;

        // Create the text field
        float typeFieldWidth = GuessWho.WIDTH * 0.75f * scaleFactor;
        float typeFieldHeight = typeFieldWidth * (10f / 50f);
        float typeFieldX = (GuessWho.WIDTH - typeFieldWidth) / 2f;
        float typeFieldY = GuessWho.HEIGHT - typeFieldHeight - 250f;

        if (textField == null) {
            textField = TypeFieldUtils.createStyledTextField("Type your question...", font, typeField, typeFieldWidth, typeFieldHeight, typeFieldX, typeFieldY);
        }

        // Create the send button
        float sendButtonWidth = GuessWho.WIDTH * 0.30f * scaleFactor;
        float sendButtonHeight = sendButtonWidth * (39f / 102f);
        float sendButtonX = (GuessWho.WIDTH - sendButtonWidth) / 1.3f;
        float sendButtonY = typeFieldY - sendButtonHeight - 30f;

        sendButton.setSize(sendButtonWidth, sendButtonHeight);
        sendButton.setPosition(sendButtonX, sendButtonY);

        // Create the done with turn button
        float doneWithTurnButtonWidth = GuessWho.WIDTH * 0.40f * scaleFactor;
        float doneWithTurnButtonHeight = doneWithTurnButtonWidth * (39f / 102f);
        float doneWithTurnButtonX = (GuessWho.WIDTH - doneWithTurnButtonWidth) / 10f;
        float doneWithTurnButtonY = typeFieldY - doneWithTurnButtonHeight - 12f;

        turnDoneButton.setSize(doneWithTurnButtonWidth, doneWithTurnButtonHeight);
        turnDoneButton.setPosition(doneWithTurnButtonX, doneWithTurnButtonY);
    }

    /**
     * Renders the view on the screen
     */
    public void render() {
        sb.begin();

        float scaleFactor = 0.9f;
        float offsetY = -130f;

        helpButtonView.render(sb);
        quitButtonView.render(sb);

        float gridWidth = GuessWho.WIDTH * 0.90f;
        float gridHeight = GuessWho.HEIGHT * 0.45f;
        float gridX = (GuessWho.WIDTH - gridWidth) / 2f;
        float gridY = GuessWho.HEIGHT * 0.30f;

        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);

        float guessButtonWidth = GuessWho.WIDTH * 0.40f;
        float guessButtonHeight = guessButtonWidth * (39f / 92f);
        float guessButtonX = (GuessWho.WIDTH - guessButtonWidth) * 6f / 7f;
        float guessButtonY = GuessWho.HEIGHT * 0.12f;

        guessButton.setSize(guessButtonWidth, guessButtonHeight);
        guessButton.setPosition(guessButtonX, guessButtonY);
        if (guessButton.getStage() == null) {
            stage.addActor(guessButton);
        }

        if (role == Role.SENDER) {

            float titleWidth = GuessWho.WIDTH * 0.50f * scaleFactor;
            float titleHeight = titleWidth * 0.10f;
            float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
            float titleY = GuessWho.HEIGHT - titleHeight - 50f + offsetY;;
            sb.draw(title, titleX, titleY, titleWidth, titleHeight);

            if (textField == null) {
                senderUI();
            }

            if (textField != null && textField.getStage() == null) {
                stage.addActor(textField);
                stage.addActor(sendButton);
                stage.addActor(turnDoneButton);
            }

        } else if (role == Role.RECEIVER) {
            receiverUI();

            if (questionFieldTextField.getStage() == null) {
                stage.addActor(questionFieldTextField);
            }

            if (yesButton.getStage() == null) {
                stage.addActor(yesButton);
            }

            if (noButton.getStage() == null) {
                stage.addActor(noButton);
            }

        }
        sb.end();

        characterBoardGrid.render(sb, shapeRenderer);
        if (Gdx.input.justTouched()) {
            characterBoardGrid.handleTouch(Gdx.input.getX(), Gdx.input.getY());

        }
        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }


    public void dispose() {
        grid.dispose();
        title.dispose();
        typeField.dispose();
        characterBoardGrid.dispose();
        shapeRenderer.dispose();
        stage.dispose();
    }

    /**
     * Returns the stage
     * @return stage
     */
    public Stage getStage() {
        return stage;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    /**
     * Returns the quit button
     * @return quit button
     */
    public QuitButtonView getQuitButtonView() {
        return quitButtonView;
    }

    /**
     * Returns the guess button at the bottom
     * @return guess button
     */
    public ImageButton getGuessButton() {
        return guessButton;
    }

    /**
     * Returns the send button at the bottom
     * @return send button
     */
    public ImageButton getSendButton() {
        return sendButton;
    }

    /**
     * Returns the text in the text field
     * @return text in the text field
     */
    public String getQuestionText() {
        return textField != null ? textField.getText() : "";
    }

    /**
     * Returns the yes button
     * @return yes button
     */
    public ImageButton getYesButton() {
        return yesButton;
    }

    /**
     * Returns the no button
     * @return no button
     */
    public ImageButton getNoButton() {
        return noButton;
    }

    /**
     * Returns the turn done button
     * @return turn done button
     */
    public ImageButton getTurnDoneButton() {
        return turnDoneButton;
    }

    /**
     * Sets the question in the text field in the middle/top
     * @param question question to be set
     */
    public void setReceivedQuestion(String question) {
        if (questionFieldTextField != null) {
            questionFieldTextField.setText(question);
        }
    }

    /**
     * Sets the answer in the text field in the middle/top
     * @param answer answer to be set
     */
    public void setReceivedAnswer(String answer) {
        if (textField != null) {
            textField.setText(answer);
        } else {
            System.out.println("Tried to set answer but textField is null!");
        }
    }

    /**
     * Sets the role of the player
     * @param role role to be set
     */
    public void setRole(Role role) {
        this.role = role;
    }

    /**
     * Sets the UI for the player either as sender or receiver
     * @param onUiReady Runnable to be called when the UI is ready
     */
    public void setUI(Runnable onUiReady){
        stage.clear();
        render();

        if (onUiReady != null) {
            onUiReady.run();
        }
    }

    /**
     * Removes the text field from the stage
     */
    public void resetTextFields() {
        if (textField != null) {
            stage.getActors().removeValue(textField, true);
            textField = null;
        }

        if (questionFieldTextField != null) {
            stage.getActors().removeValue(questionFieldTextField, true);
            questionFieldTextField = null;
        }
    }
}
