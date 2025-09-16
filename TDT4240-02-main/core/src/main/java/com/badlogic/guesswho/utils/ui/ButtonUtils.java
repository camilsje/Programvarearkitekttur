package com.badlogic.guesswho.utils.ui;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class ButtonUtils {

    /**
     * Creates a styled TextButton using up/down image textures.
     *
     * @param upPath   path to the normal button texture
     * @param downPath path to the pressed button texture
     * @return styled TextButton
     */
    public static ImageButton createImageButton(String upPath, String downPath) {
        Texture up = new Texture(upPath);
        Texture down = new Texture(downPath);

        TextureRegionDrawable upDrawable = new TextureRegionDrawable(up);
        TextureRegionDrawable downDrawable = new TextureRegionDrawable(down);

        return new ImageButton(upDrawable, downDrawable);
    }


    /**
     * Creates a styled TextButton using up/down/disabled textures and a custom font.
     *
     * @param text         Text to show on the button (can be empty string "")
     * @param upPath       Path to the normal button texture
     * @param downPath     Path to the pressed button texture
     * @param disabledPath Path to the disabled button texture
     * @param font         BitmapFont to use for the text
     * @return styled TextButton
     */
    public static TextButton createTextButton(String text, String upPath, String downPath, String disabledPath, BitmapFont font) {
        Texture up = new Texture(upPath);
        Texture down = new Texture(downPath);
        Texture disabled = (disabledPath != null) ? new Texture(disabledPath) : null;

        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.font = font;
        style.up = new TextureRegionDrawable(new TextureRegion(up));
        style.down = new TextureRegionDrawable(new TextureRegion(down));
        if (disabled != null) {
            style.disabled = new TextureRegionDrawable(new TextureRegion(disabled));
        }

        return new TextButton(text, style);
    }
}
