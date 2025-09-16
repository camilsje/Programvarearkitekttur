package com.badlogic.guesswho.view.characterViews;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.model.characterModels.CharacterModel;

import java.util.ArrayList;
import java.util.List;

public class CharacterBoardGrid {
    private final List<CharacterCard> characterCards = new ArrayList<>();
    private CharacterCard bottomCharacterCard;

    /**
     * Positions for singleplayer and multiplayer board
     */
    private static final float[][] SINGLEPLAYER_POSITIONS = {
        {104, 1970}, {334, 1970}, {562, 1970}, {794, 1970},
        {104, 1710}, {334, 1710}, {562, 1710}, {794, 1710},
        {104, 1450}, {334, 1450}, {562, 1450}, {794, 1450},
        {104, 1190}, {334, 1190}, {562, 1190}, {794, 1190}

    };
    private static final float[][] MULTIPLAYER_POSITIONS = {
        {104, 1586}, {334, 1586}, {562, 1586}, {794, 1586},
        {104, 1326}, {334, 1326}, {562, 1326}, {794, 1326},
        {104, 1066}, {334, 1066}, {562, 1066}, {794, 1066},
        {104, 806}, {334, 806}, {562, 806}, {794, 806}
    };

    /**
     * Constructor for CharacterBoardGrid
     * @param characters List of characters to be displayed on the board
     * @param isMultiplayer True if the game is multiplayer, false if singleplayer
     */
    public CharacterBoardGrid(List<CharacterModel> characters, boolean isMultiplayer) {
        float[][] positions = isMultiplayer ? MULTIPLAYER_POSITIONS : SINGLEPLAYER_POSITIONS;
        for (int i = 0; i < characters.size(); i++) {
            CharacterModel character = characters.get(i);
            float x = positions[i][0];
            float y = positions[i][1];
            characterCards.add(new CharacterCard(character, y, x));
        }
    }

    /**
     * Renders the character cards on the board
     * @param sb SpriteBatch for rendering
     * @param shapeRenderer ShapeRenderer for drawing shapes
     */
    public void render(SpriteBatch sb, ShapeRenderer shapeRenderer) {
        for (CharacterCard card : characterCards) {
            card.render(sb, shapeRenderer);
        }

        if (bottomCharacterCard != null) {
            bottomCharacterCard.render(sb, shapeRenderer);

        }
    }

    /**
     * Render the character card when the game is over
     * @param sb SpriteBatch for rendering
     * @param shapeRenderer ShapeRenderer for drawing shapes
     * @param isWinner True if the current player is the winner, false otherwise
     */
    public void render(SpriteBatch sb, ShapeRenderer shapeRenderer, boolean isWinner) {
        for (CharacterCard card : characterCards) {
            card.render(sb, shapeRenderer);
        }
        bottomCharacterCard.render(sb, shapeRenderer);
    }

    /**
     * Disposes the character cards
     */
    public void dispose() {
        for (CharacterCard card : characterCards) {
            card.dispose();
        }
    }

    /**
     * Handle touch events on the board when crossing out a character
     * @param screenX X-coordinate of the touch event
     * @param screenY Y-coordinate of the touch event
     */
    public void handleTouch(float screenX, float screenY) {
        float inputX = screenX;
        float inputY = Gdx.graphics.getHeight() - screenY;

        for (CharacterCard card : characterCards) {
            float cardX = card.getX();
            float cardY = card.getY();
            float width = 176;
            float height = 180;

            if (inputX >= cardX && inputX <= cardX + width &&
                inputY >= cardY && inputY <= cardY + height) {
                card.toggleCrossedOut();
                break;
            }
        }
    }

    /**
     * Set the bottom character card. The character selected by the player for their opponent to guess.
     * @param character Character for the button card
     */
    public void setBottomCharacterCard(CharacterModel character) {
        float bottomX = 130;
        float bottomY = 230;
        float bottomWidth = 346;
        float bottomHeight = 400;

        bottomCharacterCard = new CharacterCard(
            character,
            bottomY,
            bottomX,
            bottomWidth,
            bottomHeight,
            true
        );
    }


    /**
     * Set the the character card on the end game screen. Opponent’s Character.
     * @param character Opponent character
     */
    public void setWinningCharacterCard(CharacterModel character) {
        float bottomWidth = 385;
        float bottomHeight = bottomWidth * (400f / 346f);
        float bottomX = GuessWho.WIDTH / 2f - bottomWidth / 2f;
        float bottomY = GuessWho.HEIGHT / 2f;

        bottomCharacterCard = new CharacterCard(
            character,
            bottomY,
            bottomX,
            bottomWidth,
            bottomHeight,
            true
        );
    }
}
