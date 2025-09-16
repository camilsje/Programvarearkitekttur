package com.badlogic.guesswho.view.characterViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.characterModels.CharacterModel;
import com.badlogic.guesswho.utils.ui.FontUtils;
import com.badlogic.guesswho.utils.ui.ButtonUtils;


public abstract class AbstractCharacterView {

    protected final Stage stage;
    protected final SpriteBatch sb;
    protected final BitmapFont font;
    protected final Texture scrollBackground;
    protected Table scrollContainer;
    protected TextButton chooseButton;

    protected CharacterModel selectedCharacter = null;
    protected Table selectedCardTable = null;

    public AbstractCharacterView() {
        sb = new SpriteBatch();
        stage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT), sb);
        Gdx.input.setInputProcessor(stage);

        font = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 40);
        scrollBackground = new Texture("GameFeatures/PlaceholderQuestion.png");
    }

    /**
     * Creates the scrollable character list and sets its position and size.
     * @param characters list of characters
     * @return The container table holding the scroll pane
     */
    protected Table createScrollableCharacterList(Iterable<CharacterModel> characters) {
        Table content = new Table();
        content.top().center().pad(33);

        for (CharacterModel character : characters) {
            Table cardTable = createCharacterCardTable(character);
            content.add(cardTable).padBottom(30).row();
        }

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setScrollingDisabled(true, false);
        scrollPane.setFadeScrollBars(false);

        ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();
        scrollStyle.background = new TextureRegionDrawable(new TextureRegion(scrollBackground));
        scrollPane.setStyle(scrollStyle);

        Table container = new Table();

        float width = GuessWho.WIDTH * 0.6f;
        float height = width * 2.2f;
        float titleY = GuessWho.HEIGHT * 0.81f;
        float subtitleHeight = GuessWho.HEIGHT * 0.08f;
        float y = titleY - subtitleHeight - height- 1f;

        container.setBounds((GuessWho.WIDTH - width) / 2f, y, width, height);
        container.add(scrollPane).expand().fill();

        this.scrollContainer = container;
        return container;
    }

    /**
     * Creates a card UI element for a given character.
     * @param character character to create a card for
     * @return a Table containing the card
     */
    protected Table createCharacterCardTable(CharacterModel character) {
        Texture characterTexture = new Texture(Gdx.files.internal(character.getImagePath()));
        Image characterImage = new Image(new TextureRegionDrawable(new TextureRegion(characterTexture)));

        float cardWidth = GuessWho.WIDTH * 0.53f;
        float cardHeight = cardWidth * 180f / 176f;
        characterImage.setSize(cardWidth, cardHeight);

        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.BLACK);
        Label nameLabel = new Label(character.getName(), labelStyle);
        nameLabel.setAlignment(Align.center);

        Table cardTable = new Table();
        cardTable.add(characterImage).width(cardWidth).height(cardHeight).row();
        cardTable.add(nameLabel).padTop(10).width(cardWidth).row();
        cardTable.setBackground((Drawable) null);

        cardTable.addListener(new com.badlogic.gdx.scenes.scene2d.InputListener() {
            @Override
            public boolean touchDown(com.badlogic.gdx.scenes.scene2d.InputEvent event, float x, float y, int pointer, int button) {
                if (selectedCharacter == character) {
                    selectedCharacter = null;
                    if (selectedCardTable != null) selectedCardTable.setBackground((Drawable) null);
                    selectedCardTable = null;
                    onCharacterDeselected();
                } else {
                    if (selectedCardTable != null) selectedCardTable.setBackground((Drawable) null);
                    selectedCharacter = character;
                    selectedCardTable = cardTable;

                    Texture borderTexture = new Texture(getBorderTexturePath());
                    TextureRegionDrawable borderDrawable = new TextureRegionDrawable(new TextureRegion(borderTexture));
                    borderDrawable.setLeftWidth(20);
                    borderDrawable.setRightWidth(20);
                    borderDrawable.setTopHeight(20);
                    borderDrawable.setBottomHeight(5);
                    cardTable.setBackground(borderDrawable);

                    onCharacterSelected(character);
                }
                return true;
            }
        });

        return cardTable;
    }

    /**
     * Create a styled choose button with given textures and uses createTextButton util.
     */
    protected TextButton createChooseButton(String upPath, String downPath, String disabledPath) {
        TextButton button = ButtonUtils.createTextButton(
            "", // no text
            upPath,
            downPath,
            disabledPath,
            font
        );

        float width = GuessWho.WIDTH * 0.5f;
        float height = width * (156f / 456f);
        button.setSize(width, height);
        button.setPosition((GuessWho.WIDTH - width) / 2f, GuessWho.HEIGHT * 0.05f);
        button.setDisabled(true);

        return button;
    }

    /**
     * Create a subtitle label with given font and text.
     */
    protected Label createSubtitleLabel(BitmapFont subtitleFont, String text) {
        Label.LabelStyle style = new Label.LabelStyle(subtitleFont, Color.GRAY);
        Label label = new Label(text, style);
        label.setAlignment(Align.center);

        float width = GuessWho.WIDTH * 0.9f;
        float height = GuessWho.HEIGHT * 0.08f;
        float titleY = GuessWho.HEIGHT * 0.75f;

        label.setSize(width, height);
        label.setPosition((GuessWho.WIDTH - width) / 2f, titleY);
        return label;
    }

    /**
     * Called when a character card is selected.
     * Override in subclasses if needed.
     */
    protected void onCharacterSelected(CharacterModel character) {
        enableButton(true);
    }

    /**
     * Called when a character card is deselected.
     * Override in subclasses if needed.
     */
    protected void onCharacterDeselected() {
        enableButton(false);
    }

    /**
     * Override to provide your border texture path.
     * @return path to texture
     */
    protected abstract String getBorderTexturePath();

    /**
     * Returns the selected character.
     * @return selected character
     */
    public CharacterModel getSelectedCharacter() {
        return selectedCharacter;
    }

    /**
     * Returns the stage.
     * @return stage
     */
    public Stage getStage() {
        return stage;
    }

    /**
     * Enables or disables the choose button.
     * @param enable true to enable, false to disable
     */
    public void enableButton(boolean enable) {
        if (chooseButton != null) {
            chooseButton.setDisabled(!enable);
        }
    }

    /**
     * Disposes all resources.
     */
    public void dispose() {
        scrollBackground.dispose();
        font.dispose();
        stage.dispose();
    }
}
