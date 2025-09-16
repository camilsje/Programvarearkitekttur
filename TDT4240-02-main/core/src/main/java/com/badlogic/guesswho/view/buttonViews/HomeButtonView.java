package com.badlogic.guesswho.view.buttonViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.guesswho.GuessWho;

public class HomeButtonView {

    private final Texture homeButton;
    private final Rectangle bounds;

    public interface ClickListener {
        void onClick();
    }

    private ClickListener listener;

    /**
     * Constructor that allows setting custom position..
     */
    public HomeButtonView() {
        homeButton = new Texture("Buttons/HomeButton.png");
        float size = 80f;
        float buttonX = GuessWho.WIDTH - 945;
        float buttonY = GuessWho.HEIGHT - size - 25;

        bounds = new Rectangle(buttonX, buttonY, size, size);
    }

    /**
     * Sets the click listener for the help button.
     * @param listener This listener will be triggered when the user taps inside the button's bounds.
     */
    public void setClickListener(ClickListener listener) {
        this.listener = listener;
    }

    /**
     * Renders the home button and checks if it was clicked.
     * @param sb  The SpriteBatch used for rendering.
     */
    public void render(SpriteBatch sb) {
        sb.draw(homeButton, bounds.x, bounds.y, bounds.width, bounds.height);

        if (Gdx.input.justTouched()) {
            float x = Gdx.input.getX();
            float y = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (bounds.contains(x, y) && listener != null) {
                listener.onClick();
            }
        }
    }

    public void dispose() {
        homeButton.dispose();
    }
}

