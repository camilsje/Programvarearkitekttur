package com.badlogic.guesswho.view.characterViews;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.guesswho.model.characterModels.CharacterModel;
import com.badlogic.guesswho.utils.ui.FontUtils;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public class CharacterCard {
    private final Texture characterCard;
    private final CharacterModel character;

    private static final float WIDTH = 176;
    private static final float HEIGHT = 230;
    private float width;
    private float height;

    private float x, y;
    private BitmapFont font;

    private boolean crossedOut = false;
    private static final Texture crossTexture = new Texture("Characters/Cross.png");
    private final boolean isBottomCharacter;

    /**
     * Constructor for CharacterCard
     * @param character CharacterModel for the card
     * @param y Y-coordinate of the card
     * @param x X-coordinate of the card
     */
    public CharacterCard(CharacterModel character, float y, float x) {
        this(character, y, x, WIDTH, HEIGHT, false);
    }

    /**
     * Constructor for CharacterCard
     * @param character CharacterModel for the card
     * @param y Y-coordinate of the card
     * @param x X-coordinate of the card
     * @param width Width of the card
     * @param height Height of the card
     * @param isBottomCharacter True if the card is for the bottom character, false otherwise
     */

    public CharacterCard(CharacterModel character, float y, float x, float width, float height, boolean isBottomCharacter) {
        this.character = character;
        this.characterCard = new Texture(character.getImagePath());
        this.y = y;
        this.x = x;
        this.width = width;
        this.height = height;
        this.isBottomCharacter = isBottomCharacter;

        font = FontUtils.createFont("fonts/Quicksand-Medium.ttf", 15, Color.BLACK);
        font.getData().setScale(isBottomCharacter ? 3.5f : 2.3f);
        font.setColor(0f, 0f, 0f, 1f);
    }

    /**
     * Renders the character card on the screen
     * @param sb SpriteBatch for rendering
     * @param shapeRenderer ShapeRenderer for drawing shapes
     */
    public void render(SpriteBatch sb, ShapeRenderer shapeRenderer) {
        renderCardImage(sb);
        renderTextBackground(shapeRenderer);
        renderCharacterName(sb);
    }

    /**
     * Renders the character card image on the screen and the cross if it is crossed out by the player
     * @param sb SpriteBatch for rendering
     */
    private void renderCardImage(SpriteBatch sb) {
        sb.begin();
        sb.draw(characterCard, x, y, width, height - 50);

        if (crossedOut) {
            float crossWidth = WIDTH * 0.8f;
            float crossHeight = crossWidth;
            float crossX = x + (WIDTH - crossWidth) / 2;
            float crossY = y + ((HEIGHT - 50) - crossHeight) / 2;
            sb.draw(crossTexture, crossX, crossY, crossWidth, crossHeight);
        }

        sb.end();
    }

    /**
     * Renders the text background for the character name (white box)
     * @param shapeRenderer ShapeRenderer for drawing shapes
     */
    private void renderTextBackground(ShapeRenderer shapeRenderer) {
        float textFieldHeight = isBottomCharacter ? 80 : 50;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.WHITE);
        shapeRenderer.rect(x, y - textFieldHeight, width, textFieldHeight);
        shapeRenderer.end();
    }

    /**
     * Renders the character name on the screen inside the text background
     * @param sb SpriteBatch for rendering
     */
    private void renderCharacterName(SpriteBatch sb) {
        float textFieldHeight = isBottomCharacter ? 80 : 50;

        sb.begin();
        GlyphLayout layout = new GlyphLayout(font, character.getName());
        float textX = x + (width - layout.width) / 2;
        float textY = y - (textFieldHeight / 3);
        font.draw(sb, character.getName(), textX, textY);
        sb.end();
    }

    public void dispose() {
        characterCard.dispose();
        font.dispose();
    }

    /**
     * Set the position of the card
     * @param x X-coordinate of the card
     * @param y Y-coordinate of the card
     */
    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Toggle the crossed out state of the card. If not crossed out, it is crossed out and if crossed out, it is not.
     */
    public void toggleCrossedOut() {
        crossedOut = !crossedOut;
    }

    public float getX() { return x; }
    public float getY() { return y; }
}
