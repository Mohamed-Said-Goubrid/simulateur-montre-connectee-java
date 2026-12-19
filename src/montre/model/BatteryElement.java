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
 * Affichage simulé de la batterie.
 */
public class BatteryElement extends TextOverlayElement {
    private static final long serialVersionUID = 1L;

    public BatteryElement(int xPercent, int yPercent) {
        super("Batterie", xPercent, yPercent);
    }

    @Override
    public Rectangle draw(Graphics2D g2, Rectangle zone, WatchModel model, LocalDateTime dateTime) {
        if (!isVisible()) {
            return null;
        }
        int level = getLevel(dateTime);
        Point p = computePoint(zone);
        int width = Math.max(52, zone.width / 7);
        int height = Math.max(20, zone.width / 18);
        int x = p.x - width / 2;
        int y = p.y - height / 2;

        g2.setColor(new Color(0, 0, 0, 90));
        g2.fillRoundRect(x - 6, y - 5, width + 18, height + 10, 16, 16);

        g2.setColor(new Color(255, 255, 255, 230));
        g2.setStroke(new BasicStroke(2f));
        g2.draw(new RoundRectangle2D.Double(x, y, width, height, 10, 10));
        g2.fillRoundRect(x + width + 2, y + height / 4, 8, height / 2, 4, 4);

        Color fillColor = level > 50 ? new Color(120, 255, 150) : (level > 20 ? new Color(255, 210, 90) : new Color(255, 110, 90));
        g2.setColor(fillColor);
        int innerWidth = (width - 8) * level / 100;
        g2.fillRoundRect(x + 4, y + 4, Math.max(4, innerWidth), height - 8, 6, 6);

        Font old = g2.getFont();
        g2.setFont(new Font("SansSerif", Font.BOLD, Math.max(11, zone.width / 22)));
        FontMetrics fm = g2.getFontMetrics();
        String text = String.valueOf(level) + "%";
        g2.drawString(text, x - fm.stringWidth(text) - 10, y + fm.getAscent());
        g2.setFont(old);
        return new Rectangle(x - fm.stringWidth(text) - 12, y - 5, width + 30 + fm.stringWidth(text), height + 10);
    }

    private int getLevel(LocalDateTime dateTime) {
        return 35 + (dateTime.getMinute() * 3 + dateTime.getSecond() / 5) % 66;
    }

    @Override
    protected String getText(WatchModel model, LocalDateTime dateTime) {
        return "Batterie " + getLevel(dateTime) + "%";
    }

    @Override
    protected Color getTextColor(WatchModel model) {
        return new Color(180, 255, 150);
    }
}
