package montre.model;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.Arc2D;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDateTime;

/**
 * Exemple d'extension ajoutée sans modifier les autres éléments.
 */
public class TemperatureElement extends TextOverlayElement {
    private static final long serialVersionUID = 1L;

    public TemperatureElement(int xPercent, int yPercent) {
        super("Température", xPercent, yPercent);
    }

    @Override
    public Rectangle draw(Graphics2D g2, Rectangle zone, WatchModel model, LocalDateTime dateTime) {
        if (!isVisible()) {
            return null;
        }
        int temp = getTemp(dateTime);
        Point p = computePoint(zone);
        int size = Math.max(74, zone.width / 4);
        int x = p.x - size / 2;
        int y = p.y - size / 2;

        g2.setColor(new Color(0, 0, 0, 78));
        g2.fill(new RoundRectangle2D.Double(x - 4, y - 6, size + 8, size + 34, 26, 26));

        g2.setColor(new Color(95, 85, 40, 120));
        g2.setStroke(new BasicStroke(10f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(new Arc2D.Double(x + 10, y + 10, size - 20, size - 20, 135, 270, Arc2D.OPEN));

        int progress = Math.min(100, Math.max(0, (temp - 15) * 100 / 18));
        g2.setColor(new Color(255, 200, 55));
        g2.draw(new Arc2D.Double(x + 10, y + 10, size - 20, size - 20, 135, 270 * progress / 100.0, Arc2D.OPEN));
        g2.setColor(new Color(255, 135, 20));
        g2.draw(new Arc2D.Double(x + 10, y + 10, size - 20, size - 20, 20, 45, Arc2D.OPEN));

        Font old = g2.getFont();
        g2.setFont(new Font("SansSerif", Font.BOLD, Math.max(20, zone.width / 11)));
        FontMetrics fm = g2.getFontMetrics();
        String icon = "☀";
        g2.setColor(new Color(255, 215, 70));
        g2.drawString(icon, x + size / 2 - fm.stringWidth(icon) / 2, y + size / 2 + 6);

        g2.setFont(new Font("SansSerif", Font.BOLD, Math.max(16, zone.width / 13)));
        FontMetrics fm2 = g2.getFontMetrics();
        String text = String.valueOf(temp) + "°";
        g2.setColor(Color.WHITE);
        g2.drawString(text, x + size / 2 - fm2.stringWidth(text) / 2, y + size + 16);
        g2.setFont(old);
        return new Rectangle(x - 4, y - 6, size + 8, size + 34);
    }

    private int getTemp(LocalDateTime dateTime) {
        return 18 + (dateTime.getHour() + dateTime.getMinute() / 10) % 12;
    }

    @Override
    protected String getText(WatchModel model, LocalDateTime dateTime) {
        return "Temp. " + getTemp(dateTime) + "°C";
    }

    @Override
    protected Color getTextColor(WatchModel model) {
        return new Color(130, 210, 255);
    }
}
