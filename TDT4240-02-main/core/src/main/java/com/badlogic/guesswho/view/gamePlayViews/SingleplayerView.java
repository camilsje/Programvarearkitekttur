package com.badlogic.guesswho.view.gamePlayViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.characterModels.CharacterGridModel;
import com.badlogic.guesswho.model.questionModels.QuestionsModel;
import com.badlogic.guesswho.utils.ui.ButtonUtils;
import com.badlogic.guesswho.utils.ui.FontUtils;
import com.badlogic.guesswho.view.characterViews.CharacterBoardGrid;
import com.badlogic.guesswho.view.popUpViews.PopUpView;
import com.badlogic.guesswho.view.buttonViews.HelpButtonView;
import com.badlogic.guesswho.view.buttonViews.QuitButtonView;

import java.util.List;

public class SingleplayerView {

    private final Texture grid;
    private final Texture title;
    private final Texture placeholderBg;

    private final TextButton sendButton;
    private final TextButton guessButton;

    private final CharacterGridModel characterGridModel;
    private final CharacterBoardGrid characterBoardGrid;
    private final ShapeRenderer shapeRenderer;

    private final Stage stage;
    private final SpriteBatch sb;

    private final HelpButtonView helpButtonView;
    private final QuitButtonView quitButtonView;

    private final BitmapFont font;
    private final BitmapFont fontSelected;

    private final Table scrollContainer;
    private Texture scrollPaneTexture;

    private Label selectedLabel = null;
    private final PopUpView popupView;

    public SingleplayerView() {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        grid = new Texture("GameFeatures/GridView.png");
        title = new Texture("SubTitles/ChooseQuestion.png");
        placeholderBg = new Texture("GameFeatures/PlaceholderQuestion.png");

        popupView = new PopUpView();
        popupView.addToStage(stage);

        characterGridModel = new CharacterGridModel(false);
        characterBoardGrid = new CharacterBoardGrid(characterGridModel.getAllCharacters(), false);
        shapeRenderer = new ShapeRenderer();

        helpButtonView = new HelpButtonView();
        quitButtonView = new QuitButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);

        font = FontUtils.createFont("fonts/Quicksand-SemiBold.ttf", 50);
        fontSelected = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 50);

        scrollContainer = createScrollableQuestionArea();
        stage.addActor(scrollContainer);

        sendButton = createSendButton();
        guessButton = createGuessButton();

        stage.addActor(sendButton);
        stage.addActor(guessButton);
    }

    /**
     * Creates the send button at the bottom
     * @return TextButton for the send button
     */
    private TextButton createSendButton() {
        TextButton button = ButtonUtils.createTextButton(
            "", "Buttons/Send.png", "ButtonsClicked/Send.png", null, font
        );
        float width = GuessWho.WIDTH * 0.35f;
        float height = width * (39f / 102f);
        float x = (GuessWho.WIDTH - width) * 0.95f;
        float y = GuessWho.HEIGHT * 0.015f;
        button.setSize(width, height);
        button.setPosition(x, y);
        return button;
    }

    /**
     * Creates the guess button at the bottom
     * @return TextButton for the guess button
     */

    private TextButton createGuessButton() {
        TextButton button = ButtonUtils.createTextButton(
            "", "Buttons/guess.png", "ButtonsClicked/guess.png", null, font
        );
        float width = GuessWho.WIDTH * 0.35f;
        float height = width * (39f / 102f);
        float x = (GuessWho.WIDTH - width) * 0.05f;
        float y = GuessWho.HEIGHT * 0.015f;
        button.setSize(width, height);
        button.setPosition(x, y);
        return button;
    }

    /**
     * Creates the scrollable question area (under board and title)
     * @return Table for the scrollable question area
     */
    private Table createScrollableQuestionArea() {
        Table content = new Table();
        content.top().left().pad(20);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setScrollingDisabled(true, false);
        scrollPane.setFadeScrollBars(false);

        scrollPaneTexture = new Texture(Gdx.files.internal("GameFeatures/ScrollBar.png"));
        TextureRegionDrawable scrollPaneBackground = new TextureRegionDrawable(new TextureRegion(scrollPaneTexture));
        TextureRegionDrawable background = new TextureRegionDrawable(new TextureRegion(placeholderBg));
        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        scrollStyle.background = background;
        scrollStyle.vScrollKnob = scrollPaneBackground;
        scrollPane.setStyle(scrollStyle);
        scrollPane.setFadeScrollBars(false);

        Table container = new Table();
        float width = GuessWho.WIDTH * 0.85f;
        float height = width * (275f / 343f);
        float gridY = GuessWho.HEIGHT * 0.46f;
        float titleWidth = GuessWho.WIDTH * 0.55f;
        float titleHeight = titleWidth * 0.10f;
        float titleY = gridY - titleHeight - 60f;
        float x = (GuessWho.WIDTH - width) / 2f;
        float y = titleY - height - 20f;

        container.setBounds(x, y, width, height);
        container.add(scrollPane).expand().fill();
        return container;
    }

    /**
     * Sets the questions for the scrollable question area (inside the table)
     * @param questions List of questions to be set
     */
    public void setQuestions(List<QuestionsModel> questions) {
        Table contentTable = (Table) ((ScrollPane) scrollContainer.getChildren().first()).getWidget();
        contentTable.clearChildren();

        for (QuestionsModel question : questions) {
            Label.LabelStyle normalStyle = new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.BLACK);
            Label.LabelStyle selectedStyle = new Label.LabelStyle(fontSelected, com.badlogic.gdx.graphics.Color.valueOf("DD1C4C"));

            Label label = new Label(question.getQuestion(), normalStyle);
            label.setWrap(true);
            label.setAlignment(Align.left);

            label.addListener(new com.badlogic.gdx.scenes.scene2d.InputListener() {
                @Override
                public boolean touchDown(com.badlogic.gdx.scenes.scene2d.InputEvent event, float x, float y, int pointer, int button) {
                    if (selectedLabel != null) {
                        selectedLabel.setStyle(normalStyle);
                    }

                    selectedLabel = label;
                    selectedLabel.setStyle(selectedStyle);
                    return true;
                }
            });

            contentTable.add(label)
                .width(GuessWho.WIDTH * 0.8f)
                .padTop(10)
                .padBottom(35)
                .left()
                .row();
        }
    }

    /**
     * Renders the UI for the singleplayer view (buttons, grid, title)
     */

    public void render() {
        sb.begin();
        renderUIButtons();
        renderGrid();
        renderTitle();
        sb.end();

        characterBoardGrid.render(sb, shapeRenderer);
        handleTouchInput();

        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    /**
     * Renders the buttons for the singleplayer view in the navbar
     */
    private void renderUIButtons() {
        helpButtonView.render(sb);
        quitButtonView.render(sb);
    }

    /**
     * Renders the grid for the singleplayer view at the top
     */
    private void renderGrid() {
        float gridWidth = GuessWho.WIDTH * 0.90f;
        float gridHeight = GuessWho.HEIGHT * 0.45f;
        float gridX = (GuessWho.WIDTH - gridWidth) / 2f;
        float gridY = GuessWho.HEIGHT * 0.46f;
        sb.draw(grid, gridX, gridY, gridWidth, gridHeight);
    }

    /**
     * Renders the title for the singleplayer view under grid (character board)
     */
    private void renderTitle() {
        float gridY = GuessWho.HEIGHT * 0.46f;
        float titleWidth = GuessWho.WIDTH * 0.75f;
        float titleHeight = titleWidth * 0.08f;
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = gridY - titleHeight - 50f;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
    }

    /**
     * Handles touch input for the singleplayer view when a character is clicked and crossed out
     */
    private void handleTouchInput() {
        if (Gdx.input.justTouched()) {
            characterBoardGrid.handleTouch(Gdx.input.getX(), Gdx.input.getY());
        }
    }

    public void dispose() {
        grid.dispose();
        title.dispose();
        placeholderBg.dispose();
        font.dispose();
        characterBoardGrid.dispose();
        shapeRenderer.dispose();
        stage.dispose();
        scrollPaneTexture.dispose();
    }

    /**
     * Gets the help button view for the singleplayer view
     * @return HelpButtonView for the singleplayer view
     */
    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    /**
     * Gets the quit button view for the singleplayer view
     * @return QuitButtonView for the singleplayer view
     */
    public QuitButtonView getQuitButtonView() {
        return quitButtonView;
    }

    /**
     * Gets the stage for the singleplayer view
     * @return Stage for the singleplayer view
     */
    public Stage getStage() {
        return stage;
    }

    /**
     * Gets the send button for the singleplayer view
     * @return TextButton for the send button
     */
    public TextButton getSendButton() {
        return sendButton;
    }

    /**
     * Gets the guess button for the singleplayer view
     * @return TextButton for the guess button
     */
    public TextButton getGuessButton() {
        return guessButton;
    }

    /**
     * Gets the selected question for the singleplayer view
     * @return String for the selected question
     */
    public String getSelectedQuestion() {
        return selectedLabel != null ? selectedLabel.getText().toString() : null;
    }

    /**
     * Gets the popup view for the singleplayer view
     * @return PopUpView for the singleplayer view
     */
    public PopUpView getPopupView() {
        return popupView;
    }
}
