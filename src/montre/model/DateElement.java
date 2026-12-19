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
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Affichage de la date.
 */
public class DateElement extends TextOverlayElement {
    private static final long serialVersionUID = 1L;

    public DateElement(int xPercent, int yPercent) {
        super("Date", xPercent, yPercent);
    }

    @Override
    public Rectangle draw(Graphics2D g2, Rectangle zone, WatchModel model, LocalDateTime dateTime) {
        if (!isVisible() || model.getStyle().getDateDisplayMode() == DateDisplayMode.NONE) {
            return null;
        }

        String text = getText(model, dateTime).toUpperCase(Locale.FRENCH);
        Font old = g2.getFont();
        g2.setFont(new Font("SansSerif", Font.BOLD, Math.max(15, zone.width / 16)));
        FontMetrics fm = g2.getFontMetrics();
        int width = fm.stringWidth(text) + 26;
        int height = fm.getHeight() + 10;

        Point p = computePoint(zone);
        int x = p.x - width / 2;
        int y = p.y - height / 2;

        g2.setColor(new Color(0, 0, 0, 95));
        g2.fill(new RoundRectangle2D.Double(x, y, width, height, 18, 18));
        g2.setColor(new Color(255, 255, 255, 45));
        g2.setStroke(new BasicStroke(1.1f));
        g2.draw(new RoundRectangle2D.Double(x, y, width, height, 18, 18));
        g2.setColor(new Color(245, 245, 245));
        g2.drawString(text, x + 13, y + 6 + fm.getAscent());
        g2.setFont(old);
        return new Rectangle(x, y, width, height);
    }

    @Override
    protected String getText(WatchModel model, LocalDateTime dateTime) {
        DateDisplayMode mode = model.getStyle().getDateDisplayMode();
        if (mode == DateDisplayMode.NONE) {
            return "";
        }
        if (mode == DateDisplayMode.SHORT) {
            return dateTime.format(DateTimeFormatter.ofPattern("dd.MM EEE", Locale.ENGLISH));
        }
        if (mode == DateDisplayMode.DAY_MONTH) {
            return dateTime.format(DateTimeFormatter.ofPattern("MM.dd EEE", Locale.ENGLISH));
        }
        return dateTime.format(DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy", Locale.FRENCH));
    }
}
