package montre.model;

import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Élément optionnel positionnable sur l'écran.
 */
public abstract class OverlayElement implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private int xPercent;
    private int yPercent;
    private boolean visible;

    protected OverlayElement(String name, int xPercent, int yPercent) {
        this.name = name;
        this.xPercent = xPercent;
        this.yPercent = yPercent;
        this.visible = true;
    }

    public String getName() {
        return name;
    }

    public int getXPercent() {
        return xPercent;
    }

    public void setXPercent(int xPercent) {
        this.xPercent = clamp(xPercent);
    }

    public int getYPercent() {
        return yPercent;
    }

    public void setYPercent(int yPercent) {
        this.yPercent = clamp(yPercent);
    }

    public void setPosition(int xPercent, int yPercent) {
        this.xPercent = clamp(xPercent);
        this.yPercent = clamp(yPercent);
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public Point computePoint(Rectangle zone) {
        int x = zone.x + zone.width * this.xPercent / 100;
        int y = zone.y + zone.height * this.yPercent / 100;
        return new Point(x, y);
    }

    public abstract Rectangle draw(Graphics2D g2, Rectangle zone, WatchModel model, LocalDateTime dateTime);

    protected int clamp(int value) {
        if (value < 0) {
            return 0;
        }
        if (value > 100) {
            return 100;
        }
        return value;
    }
}
