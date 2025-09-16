package com.badlogic.guesswho.view.buttonViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;


public class LeaderboardButtonView {

    private final Texture leaderboardButton;
    private final Rectangle bounds;


    public interface ClickListener {
        void onClick();
    }

    private ClickListener listener;

    /**
     * Constructor that allows setting custom position.
     * @param x The X position of the button.
     * @param y The Y position of the button.
     */
    public LeaderboardButtonView(float x, float y) {
        leaderboardButton = new Texture("Buttons/LeaderboardButton.png");
        float size = 105f;

        bounds = new Rectangle(x, y, size, size);
    }

    /**
     * Sets the click listener for the leaderboard button.
     * @param listener This listener will be triggered when the user taps inside the button's bounds.
     */
    public void setClickListener(ClickListener listener) {
        this.listener = listener;
    }

    /**
     * Renders the leaderboard button and checks if it was clicked.
     * @param sb  The SpriteBatch used for rendering.
     */
    public void render(SpriteBatch sb) {
        sb.draw(leaderboardButton, bounds.x, bounds.y, bounds.width, bounds.height);

        if (Gdx.input.justTouched()) {
            float x = Gdx.input.getX();
            float y = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (bounds.contains(x, y) && listener != null) {
                listener.onClick();
            }
        }
    }

    public void dispose() {
        leaderboardButton.dispose();
    }
}
