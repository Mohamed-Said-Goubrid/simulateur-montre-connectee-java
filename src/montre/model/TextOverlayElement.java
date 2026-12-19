package montre.model;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDateTime;

/**
 * Classe abstraite factorisant le dessin d'un petit cartouche texte.
 */
public abstract class TextOverlayElement extends OverlayElement {
    private static final long serialVersionUID = 1L;

    protected TextOverlayElement(String name, int xPercent, int yPercent) {
        super(name, xPercent, yPercent);
    }

    @Override
    public Rectangle draw(Graphics2D g2, Rectangle zone, WatchModel model, LocalDateTime dateTime) {
        if (!isVisible()) {
            return null;
        }

        String text = getText(model, dateTime);
        Font oldFont = g2.getFont();
        g2.setFont(new Font("SansSerif", Font.BOLD, Math.max(12, zone.width / 18)));
        FontMetrics fm = g2.getFontMetrics();

        int paddingX = 8;
        int paddingY = 6;
        int width = fm.stringWidth(text) + 2 * paddingX;
        int height = fm.getHeight() + 2 * paddingY;

        Point p = computePoint(zone);
        int x = p.x - width / 2;
        int y = p.y - height / 2;

        g2.setColor(new Color(0, 0, 0, 110));
        g2.fill(new RoundRectangle2D.Double(x, y, width, height, 14, 14));
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(1.2f));
        g2.draw(new RoundRectangle2D.Double(x, y, width, height, 14, 14));

        g2.setColor(getTextColor(model));
        g2.drawString(text, x + paddingX, y + paddingY + fm.getAscent());
        g2.setFont(oldFont);

        return new Rectangle(x, y, width, height);
    }

    protected Color getTextColor(WatchModel model) {
        return Color.WHITE;
    }

    protected abstract String getText(WatchModel model, LocalDateTime dateTime);
}
