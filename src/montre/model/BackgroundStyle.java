package montre.model;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;

import javax.imageio.ImageIO;

/**
 * Description du fond de la montre.
 */
public class BackgroundStyle implements Serializable {
    private static final long serialVersionUID = 1L;

    private BackgroundMode mode;
    private Color primaryColor;
    private Color secondaryColor;
    private String imagePath;
    private transient BufferedImage cachedImage;

    public BackgroundStyle() {
        this.mode = BackgroundMode.GRADIENT;
        this.primaryColor = new Color(32, 32, 32);
        this.secondaryColor = new Color(90, 140, 210);
        this.imagePath = "";
    }

    public BackgroundMode getMode() {
        return mode;
    }

    public void setMode(BackgroundMode mode) {
        this.mode = mode;
    }

    public Color getPrimaryColor() {
        return primaryColor;
    }

    public void setPrimaryColor(Color primaryColor) {
        this.primaryColor = primaryColor;
    }

    public Color getSecondaryColor() {
        return secondaryColor;
    }

    public void setSecondaryColor(Color secondaryColor) {
        this.secondaryColor = secondaryColor;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath == null ? "" : imagePath;
        this.cachedImage = null;
    }

    public BufferedImage getImage() {
        if (this.imagePath == null || this.imagePath.trim().isEmpty()) {
            return null;
        }
        if (this.cachedImage == null) {
            try {
                this.cachedImage = ImageIO.read(new File(this.imagePath));
            } catch (IOException e) {
                this.cachedImage = null;
            }
        }
        return this.cachedImage;
    }
}
