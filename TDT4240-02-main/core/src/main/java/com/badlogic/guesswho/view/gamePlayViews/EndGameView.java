package com.badlogic.guesswho.view.gamePlayViews;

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

public class EndGameView {
    private Texture subTitle;
    private Texture title;
    private final BitmapFont font;

    private final Stage stage;
    private final SpriteBatch sb;
    private final boolean isWinner;

    private final LeaderboardButtonView leaderboardButtonView;

    private final HelpButtonView helpButtonView;

    private TextButton newGameButton;

    private TextButton leaderboardButton;


    /**
     * Constructor for EndGameView
     * @param isWinner True if the player won, false otherwise
     */
    public EndGameView(boolean isWinner) {
        this.isWinner = isWinner;

        leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        helpButtonView = new HelpButtonView();

        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        font = new BitmapFont();
        font.getData().setScale(2f);

        loadTitleTextures();
        createButtons();
        layoutButtons();
        addActorsToStage();
    }

    /**
     * Loads the title textures for the winning and losing state
     */
    private void loadTitleTextures() {
        if (isWinner) {
            title = new Texture("Titles/WinningTitle.png");
            subTitle = new Texture("SubTitles/WinningSubTitle.png");
        } else {
            title = new Texture("Titles/LosingTitle.png");
            subTitle = new Texture("SubTitles/LosingSubTitle.png");
        }
    }

    /**
     * Creates the buttons
     */
    private void createButtons() {
        newGameButton = ButtonUtils.createTextButton(
            "",
            "Buttons/NewGame.png",
            "ButtonsClicked/NewGameClicked.png",
            null,
            font
        );

        leaderboardButton = ButtonUtils.createTextButton(
            "",
            "Buttons/GoToLeaderboard.png",
            "ButtonsClicked/GoToLeaderboardClicked.png",
            null,
            font
        );
    }

    /**
     * Sets position and size of the buttons
     */
    private void layoutButtons() {
        float buttonWidth  = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;

        newGameButton.setSize(buttonWidth, buttonHeight);
        newGameButton.setPosition(buttonX, GuessWho.HEIGHT * 0.38f);

        leaderboardButton.setSize(buttonWidth, buttonHeight);
        leaderboardButton.setPosition(buttonX, GuessWho.HEIGHT * 0.28f);
    }

    /**
     * Adds actors to the stage
     */
    private void addActorsToStage() {
        stage.addActor(newGameButton);
        stage.addActor(leaderboardButton);
    }

    /**
     * Renders the view on the screen (title, subtitles and buttons)
     */
    public void render() {
        sb.begin();

        renderButtons();
        renderTitle();
        renderSubTitle();

        sb.end();

        stage.draw();
    }

    /**
     * Renders the buttons on the screen
     */
    private void renderButtons() {
        leaderboardButtonView.render(sb);
        helpButtonView.render(sb);
    }

    /**
     * Position and size the title
     */
    private void renderTitle() {
        float titleWidth = GuessWho.WIDTH * 0.8f;
        float titleHeight = titleWidth * (200f / 750f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT * 0.8f;

        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
    }

    /**
     * Position and size the subtitle
     */
    private void renderSubTitle() {
        float subTitleHeight;
        if (isWinner) {
            subTitleHeight = GuessWho.HEIGHT * 0.045f;
        } else {
            subTitleHeight = GuessWho.HEIGHT * 0.03f;
        }

        float subTitleWidth;
        if (isWinner) {
            subTitleWidth = subTitleHeight * (933f / 157f);
        } else {
            subTitleWidth = subTitleHeight * (1192f / 96f);
        }

        float titleY = GuessWho.HEIGHT * 0.8f;
        float titleHeight = GuessWho.WIDTH * 0.8f * (200f / 750f);
        float subTitleY = titleY - titleHeight - 20f;
        float subTitleX = (GuessWho.WIDTH - subTitleWidth) / 2f;

        sb.draw(subTitle, subTitleX, subTitleY, subTitleWidth, subTitleHeight);
    }

    /**
     * Let the stage process its actors.
     */
    public void update(float dt) {
        stage.act(dt);
    }

    public void dispose() {
        subTitle.dispose();
        title.dispose();
        font.dispose();
        stage.dispose();

    }

    /**
     * Returns the stage, new game button, leaderboard button and help button
     * @return stage, new game button, leaderboard button and help button
     */
    public Stage getStage() {
        return stage;
    }

    public TextButton getNewGameButton() {
        return newGameButton;
    }

    public TextButton getLeaderboardButton() {
        return leaderboardButton;
    }

    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }
}
