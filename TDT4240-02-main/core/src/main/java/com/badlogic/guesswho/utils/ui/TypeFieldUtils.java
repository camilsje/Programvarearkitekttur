package com.badlogic.guesswho.utils.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;

public class TypeFieldUtils {

    /**
     * Create a styled TextField with a background texture.
     * @param messageText Text to display in the text field
     * @param font Font to use
     * @param backgroundTexture Texture to use as the background
     * @param width Width of the text field
     * @param height Height of the text field
     * @param x X-coordinate of the text field
     * @param y Y-coordinate of the text field
     * @return The created TextField
     */
    public static TextField createStyledTextField(String messageText, BitmapFont font, Texture backgroundTexture,
                                                  float width, float height, float x, float y) {
        Drawable background = new TextureRegionDrawable(new TextureRegion(backgroundTexture));

        TextField.TextFieldStyle style = new TextField.TextFieldStyle();
        style.font = font;
        style.fontColor = Color.BLACK;
        style.background = background;

        style.messageFont = font;
        style.messageFontColor = Color.LIGHT_GRAY;

        TextField textField = new TextField("", style);
        textField.setMessageText(messageText);
        textField.setAlignment(Align.center);
        textField.setFocusTraversal(true);
        textField.setMaxLength(100);
        textField.setBounds(x, y, width, height);

        return textField;
    }
}
