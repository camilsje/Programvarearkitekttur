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

public class StartGameView {

    private final Stage stage;
    private final Texture logo;
    private final Texture title;

    private final BitmapFont font;
    private final TextButton createButton;
    private final TextButton joinButton;

    private final LeaderboardButtonView leaderboardButtonView;
    private final HelpButtonView helpButtonView;

    private final SpriteBatch sb;

    public StartGameView() {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        leaderboardButtonView = new LeaderboardButtonView(GuessWho.WIDTH - 130, GuessWho.HEIGHT - 125);
        helpButtonView = new HelpButtonView();

        logo = new Texture("Logo/logo.png");
        title = new Texture("SubTitles/AlreadyCreatedAGamePin.png");

        font = createFont();

        createButton = createCreateGameButton();
        joinButton = createJoinGameButton();

        addActorsToStage();
    }


    private BitmapFont createFont() {
        BitmapFont f = new BitmapFont();
        f.getData().setScale(2f);
        return f;
    }

    /**
     * Creates the create game button (over join game)
     * @return TextButton for the create game button
     */
    private TextButton createCreateGameButton() {
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.38f;

        TextButton button = ButtonUtils.createTextButton(
            "",
            "Buttons/CreateGame.png",
            "ButtonsClicked/CreateGame.png",
            null,
            font
        );
        button.setSize(buttonWidth, buttonHeight);
        button.setPosition(buttonX, buttonY);
        return button;
    }

    /**
     * Creates the join game button (under create game)
     * @return TextButton for the join game button
     */
    private TextButton createJoinGameButton() {
        float buttonWidth = GuessWho.WIDTH * 0.85f;
        float buttonHeight = buttonWidth * (55f / 295f);
        float buttonX = (GuessWho.WIDTH - buttonWidth) / 2f;
        float buttonY = GuessWho.HEIGHT * 0.28f;

        TextButton button = ButtonUtils.createTextButton(
            "",
            "Buttons/JoinAGame.png",
            "ButtonsClicked/JoinGame.png",
            null,
            font
        );
        button.setSize(buttonWidth, buttonHeight);
        button.setPosition(buttonX, buttonY);
        return button;
    }

    /**
     * Adds the actors to the stage
     */
    private void addActorsToStage() {
        stage.addActor(createButton);
        stage.addActor(joinButton);
    }

    public void render() {
        sb.begin();
        renderButtons();
        renderLogo();
        renderTitle();
        sb.end();
        stage.draw();
    }

    /**
     * Renders the utility buttons (in navbar)
     */
    private void renderButtons() {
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
     * Renders the title (under logo and over buttons)
     */
    private void renderTitle() {
        float titleWidth = GuessWho.WIDTH * 0.80f;
        float titleHeight = titleWidth * (287f / 1372f);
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

    /**
     * Gets the leaderboard, help button, stage, create button and join button
     * @return LeaderboardButtonView for the leaderboard button, HelpButtonView, Stage, createButton and joinButton
     */
    public LeaderboardButtonView getLeaderboardButtonView() {
        return leaderboardButtonView;
    }

    public HelpButtonView getHelpButtonView() {
        return helpButtonView;
    }

    public Stage getStage() {
        return stage;
    }

    public TextButton getCreateButton() {
        return createButton;
    }

    public TextButton getJoinButton() {
        return joinButton;
    }
}
