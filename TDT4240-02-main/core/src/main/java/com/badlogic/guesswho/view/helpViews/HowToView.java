package com.badlogic.guesswho.view.helpViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.utils.ui.FontUtils;
import com.badlogic.guesswho.view.buttonViews.BackButtonView;
import com.badlogic.guesswho.view.buttonViews.LeaderboardButtonView;

public class HowToView {

    private final Texture title;
    private final String howToText;

    private final Stage stage;
    private final SpriteBatch sb;

    private final boolean inGame;
    private BackButtonView backButtonView;



    /**
     * Constructor for the HowToView class.
     * @param inGame  True if the player is in a game, otherwise false
     */
    public HowToView(boolean inGame) {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        this.inGame = inGame;
        backButtonView = new BackButtonView();

        if (inGame) {
            title = new Texture("Titles/HowToPlay.png");
            howToText = Gdx.files.internal("TextFiles/HowToPlay.txt").readString();
        } else {
            title = new Texture("Titles/HowToCreateAGame.png");
            howToText = Gdx.files.internal("TextFiles/HowToCreateGame.txt").readString();
        }

        setupUI();
    }

    /**
     * Renders the title and home button.
     */
    public void render() {
        sb.begin();

        drawTitle();
        backButtonView.render(sb);

        sb.end();

        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();
    }

    public void dispose() {
        title.dispose();
        stage.dispose();
        sb.dispose();
    }

    /**
     *  Gets the back button view.
     * @return The back button view
     */
    public BackButtonView getBackButtonView() {
        return backButtonView;
    }


    /**
     * Sets up the user interface (UI) for the game
     *
     */
    private void setupUI() {
        Table table = createTable();
        String[] lines = howToText.split("\n");

        for (String line : lines) {
            Label text = createStyledLines(line);
            text.setWrap(true);
            text.setAlignment(Align.topLeft);
            table.add(text).width(GuessWho.WIDTH * 0.9f).left().top().row();
            table.add().height(20).row(); // add spacing between lines
        }

        stage.addActor(table);
    }

    /**
     * Creates a table to organize the UI elements.
     * @return The created table
     */
    private Table createTable(){
        Table table = new Table();
        table.setFillParent(true);
        table.top().padTop(400).padLeft(60).padRight(60);
        return table;
    }

    /**
     * Creates a styled label for the given line.
     * @param line The line to create a label for
     * @return The created label with the specified style
     */
    private Label createStyledLines(String line){
        if (isSubtitle(line)) {
            return createStyledLabel(line, 38, "fonts/Quicksand-Bold.ttf"); // subtitle
        } else if (isSubsubtitle(line)) {
            return createStyledLabel(line, 36, "fonts/Quicksand-SemiBold.ttf"); // subsubtitle
        } else {
            return createStyledLabel(line, 36, "fonts/Quicksand-Medium.ttf"); // regular text
        }

    }

    /**
     * Creates a styled label with the given text, font size, and font path.
     * @param text The text to display in the label
     * @param fontSize The font size to use
     * @param fontPath The path to the font file
     * @return The created label with the specified style
     */
    private Label createStyledLabel(String text, int fontSize, String fontPath) {
        BitmapFont font = FontUtils.createFont(fontPath, fontSize, Color.BLACK);
        Label.LabelStyle style = new Label.LabelStyle(font, Color.BLACK);
        return new Label(text, style);
    }

    /**
     * Draws the title and place it in the center of the screen.
     */
    private void drawTitle() {
        float titleWidth = GuessWho.WIDTH * 0.8f;
        float titleHeight = titleWidth * (119f / 335f);
        float titleX = (GuessWho.WIDTH - titleWidth) / 2f;
        float titleY = GuessWho.HEIGHT - titleHeight - 100;
        sb.draw(title, titleX, titleY, titleWidth, titleHeight);
    }

    /**
     * @param line The line to check
     * @return True if the line is a subtitle, false otherwise
     * */
    private boolean isSubtitle(String line) {
        line = line.trim().toLowerCase();

        return
            line.equals("singleplayer") ||
                line.equals("multiplayer") ||
                line.equals("when you are in a game:") ||
                line.startsWith("open the app:");
    }

    /**
     * @param line The line to check
     * @return True if the line is a subsubtitle, false otherwise
     */
    private boolean isSubsubtitle(String line) {
        line = line.trim().toLowerCase();

        return line.equals("how to play:")
            || line.equals("3. creating a game:")
            || line.equals("4. joining a game:");

    }

    public Stage getStage() {
        return stage;
    }


}





