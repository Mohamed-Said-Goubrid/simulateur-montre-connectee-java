package montre.view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RadialGradientPaint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JPanel;

import montre.model.BackgroundMode;
import montre.model.CaseShape;
import montre.model.DisplayMode;
import montre.model.OverlayElement;
import montre.model.SecondDisplayMode;
import montre.model.TimeSourceMode;
import montre.model.WatchModel;
import montre.model.WatchStyle;

/**
 * Composant responsable du dessin de la montre.
 */
public class WatchPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private WatchModel model;
    private long customStartRealMillis;
    private final Map<String, Rectangle> elementBounds;
    private OverlayElement draggedElement;

    public WatchPanel(WatchModel model) {
        this.model = model;
        this.customStartRealMillis = System.currentTimeMillis();
        this.elementBounds = new HashMap<String, Rectangle>();
        this.setPreferredSize(new Dimension(560, 560));
        this.setBackground(new Color(20, 22, 28));
        this.installMouseHandling();
    }

    public void setModel(WatchModel model) {
        this.model = model;
        this.resetSimulationReference();
        this.repaint();
    }

    public WatchModel getModel() {
        return model;
    }

    public void resetSimulationReference() {
        this.customStartRealMillis = System.currentTimeMillis();
    }

    public LocalDateTime getDisplayedDateTime() {
        if (this.model.getTimeSourceMode() == TimeSourceMode.COMPUTER) {
            return LocalDateTime.now();
        }
        long elapsedMillis = System.currentTimeMillis() - this.customStartRealMillis;
        return this.model.getCustomStartTime().plus(Duration.ofMillis(elapsedMillis));
    }

    private void installMouseHandling() {
        MouseAdapter adapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                draggedElement = findElementAt(e.getPoint());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                draggedElement = null;
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (draggedElement != null) {
                    Rectangle zone = computeWatchBounds();
                    int xPercent = (e.getX() - zone.x) * 100 / Math.max(1, zone.width);
                    int yPercent = (e.getY() - zone.y) * 100 / Math.max(1, zone.height);
                    draggedElement.setPosition(xPercent, yPercent);
                    repaint();
                }
            }
        };
        this.addMouseListener(adapter);
        this.addMouseMotionListener(adapter);
    }

    private OverlayElement findElementAt(Point point) {
        for (OverlayElement element : this.model.getElements()) {
            Rectangle rect = this.elementBounds.get(element.getName());
            if (rect != null && rect.contains(point)) {
                return element;
            }
        }
        return null;
    }

    private Rectangle computeWatchBounds() {
        WatchStyle style = this.model.getStyle();
        int wanted = style.getSize();
        int size = Math.min(Math.min(this.getWidth() - 90, this.getHeight() - 90), wanted);
        size = Math.max(220, size);
        int x = (this.getWidth() - size) / 2;
        int y = (this.getHeight() - size) / 2;
        return new Rectangle(x, y, size, size);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        LocalDateTime now = getDisplayedDateTime();
        Rectangle zone = computeWatchBounds();
        WatchStyle style = this.model.getStyle();
        Shape clip = buildCaseShape(zone, style.getCaseShape());

        paintOuterShadow(g2, zone, style.getCaseShape());
        paintBackground(g2, zone, clip, style);
        paintGlass(g2, zone, clip);
        paintMarkers(g2, zone, style);
        paintDisplay(g2, zone, style, now);
        paintOverlays(g2, zone, now);
        paintCaseBorder(g2, zone, style.getCaseShape());
        paintHelp(g2);
        g2.dispose();
    }

    private Shape buildCaseShape(Rectangle zone, CaseShape caseShape) {
        if (caseShape == CaseShape.SQUARE) {
            int arc = Math.max(26, zone.width / 5);
            return new RoundRectangle2D.Double(zone.x, zone.y, zone.width, zone.height, arc, arc);
        }
        return new Ellipse2D.Double(zone.x, zone.y, zone.width, zone.height);
    }

    private void paintOuterShadow(Graphics2D g2, Rectangle zone, CaseShape caseShape) {
        Stroke old = g2.getStroke();
        for (int i = 18; i >= 1; i--) {
            int alpha = 8 + i * 2;
            g2.setColor(new Color(0, 0, 0, alpha));
            if (caseShape == CaseShape.SQUARE) {
                int arc = Math.max(26, zone.width / 5) + i;
                g2.setStroke(new BasicStroke(2.2f));
                g2.draw(new RoundRectangle2D.Double(zone.x - i / 2.0, zone.y - i / 2.0,
                        zone.width + i, zone.height + i, arc, arc));
            } else {
                g2.setStroke(new BasicStroke(2.2f));
                g2.draw(new Ellipse2D.Double(zone.x - i / 2.0, zone.y - i / 2.0, zone.width + i, zone.height + i));
            }
        }
        g2.setStroke(old);
    }

    private void paintBackground(Graphics2D g2, Rectangle zone, Shape clip, WatchStyle style) {
        Shape oldClip = g2.getClip();
        g2.setClip(clip);

        if (style.getBackgroundStyle().getMode() == BackgroundMode.SOLID) {
            g2.setColor(style.getBackgroundStyle().getPrimaryColor());
            g2.fill(zone);
        } else if (style.getBackgroundStyle().getMode() == BackgroundMode.GRADIENT) {
            GradientPaint gp = new GradientPaint(zone.x, zone.y, style.getBackgroundStyle().getPrimaryColor(),
                    zone.x + zone.width, zone.y + zone.height, style.getBackgroundStyle().getSecondaryColor());
            g2.setPaint(gp);
            g2.fill(zone);
        } else {
            BufferedImage image = style.getBackgroundStyle().getImage();
            if (image != null) {
                g2.drawImage(image, zone.x, zone.y, zone.width, zone.height, null);
            } else {
                GradientPaint gp = new GradientPaint(zone.x, zone.y, style.getBackgroundStyle().getPrimaryColor(),
                        zone.x + zone.width, zone.y + zone.height, style.getBackgroundStyle().getSecondaryColor());
                g2.setPaint(gp);
                g2.fill(zone);
            }
        }

        RadialGradientPaint glow = new RadialGradientPaint(
                new Point(zone.x + zone.width / 2, zone.y + zone.height / 2),
                zone.width / 2.0f,
                new float[] { 0f, 0.6f, 1f },
                new Color[] {
                        new Color(30, 40, 55, 90),
                        new Color(5, 7, 10, 40),
                        new Color(0, 0, 0, 140)
                });
        g2.setPaint(glow);
        g2.fill(zone);
        g2.setClip(oldClip);
    }

    private void paintGlass(Graphics2D g2, Rectangle zone, Shape clip) {
        Shape oldClip = g2.getClip();
        g2.setClip(clip);
        GradientPaint shine = new GradientPaint(zone.x, zone.y, new Color(255, 255, 255, 90),
                zone.x, zone.y + zone.height / 2, new Color(255, 255, 255, 0));
        g2.setPaint(shine);
        g2.fillRoundRect(zone.x + 10, zone.y + 10, zone.width - 20, zone.height / 3, 36, 36);
        g2.setClip(oldClip);
    }

    private void paintMarkers(Graphics2D g2, Rectangle zone, WatchStyle style) {
        if (style.getDisplayMode() == DisplayMode.DIGITAL) {
            return;
        }
        int cx = zone.x + zone.width / 2;
        int cy = zone.y + zone.height / 2;
        int radius = zone.width / 2;
        g2.setColor(new Color(255, 255, 255, 140));
        for (int i = 0; i < 60; i++) {
            double angle = Math.toRadians(i * 6 - 90);
            int outer = radius - 15;
            int inner = i % 5 == 0 ? radius - 34 : radius - 24;
            int x1 = cx + (int) (Math.cos(angle) * inner);
            int y1 = cy + (int) (Math.sin(angle) * inner);
            int x2 = cx + (int) (Math.cos(angle) * outer);
            int y2 = cy + (int) (Math.sin(angle) * outer);
            Stroke old = g2.getStroke();
            g2.setStroke(new BasicStroke(i % 5 == 0 ? 2.6f : 1.1f));
            g2.draw(new Line2D.Double(x1, y1, x2, y2));
            g2.setStroke(old);
        }
    }

    private void paintDisplay(Graphics2D g2, Rectangle zone, WatchStyle style, LocalDateTime now) {
        if (style.getDisplayMode() == DisplayMode.ANALOG || style.getDisplayMode() == DisplayMode.BOTH) {
            paintAnalog(g2, zone, style, now);
        }
        if (style.getDisplayMode() == DisplayMode.DIGITAL || style.getDisplayMode() == DisplayMode.BOTH) {
            paintDigital(g2, zone, style, now);
        }
        if (style.getSecondDisplayMode() == SecondDisplayMode.MINI_DIAL) {
            paintMiniSecondDial(g2, zone, style, now);
        }
        if (style.getSecondDisplayMode() == SecondDisplayMode.DIGITAL) {
            paintDigitalSeconds(g2, zone, style, now);
        }
    }

    private void paintAnalog(Graphics2D g2, Rectangle zone, WatchStyle style, LocalDateTime now) {
        int cx = zone.x + zone.width / 2;
        int cy = zone.y + zone.height / 2;
        int radius = zone.width / 2;

        double hourAngle = Math.toRadians((now.getHour() % 12 + now.getMinute() / 60.0) * 30 - 90);
        double minuteAngle = Math.toRadians((now.getMinute() + now.getSecond() / 60.0) * 6 - 90);
        double secondAngle = Math.toRadians((now.getSecond() + now.getNano() / 1_000_000_000.0) * 6 - 90);

        g2.setColor(new Color(255, 255, 255, 24));
        g2.fill(new Ellipse2D.Double(cx - radius / 2.7, cy - radius / 2.7, radius / 1.35, radius / 1.35));
        drawHand(g2, cx, cy, radius - 110, hourAngle, style.getHandColor(), 8f);
        drawHand(g2, cx, cy, radius - 70, minuteAngle, style.getHandColor(), 5f);

        if (style.getSecondDisplayMode() == SecondDisplayMode.MAIN_HAND) {
            drawHand(g2, cx, cy, radius - 48, secondAngle, style.getSecondHandColor(), 2.2f);
        }

        g2.setColor(new Color(245, 245, 245));
        g2.fill(new Ellipse2D.Double(cx - 7, cy - 7, 14, 14));
        g2.setColor(new Color(255, 140, 80));
        g2.fill(new Ellipse2D.Double(cx - 3, cy - 3, 6, 6));
    }

    private void drawHand(Graphics2D g2, int cx, int cy, int length, double angle, Color color, float thickness) {
        int x = cx + (int) (Math.cos(angle) * length);
        int y = cy + (int) (Math.sin(angle) * length);
        Stroke old = g2.getStroke();
        g2.setColor(new Color(0, 0, 0, 60));
        g2.setStroke(new BasicStroke(thickness + 1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(new Line2D.Double(cx + 1, cy + 2, x + 1, y + 2));
        g2.setColor(color);
        g2.setStroke(new BasicStroke(thickness, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.draw(new Line2D.Double(cx, cy, x, y));
        g2.setStroke(old);
    }

    private void paintDigital(Graphics2D g2, Rectangle zone, WatchStyle style, LocalDateTime now) {
        String text = now.format(DateTimeFormatter.ofPattern("HH:mm"));
        if (style.getDisplayMode() == DisplayMode.BOTH) {
            text = now.format(DateTimeFormatter.ofPattern("HH:mm"));
        }

        Font old = g2.getFont();
        int fontSize = Math.max(32, Math.min(style.getDigitalFontSize(), zone.width / 3));
        Font font = new Font(style.getDigitalFontFamily(), Font.BOLD, fontSize);
        g2.setFont(font);
        FontMetrics fm = g2.getFontMetrics();
        int width = fm.stringWidth(text);
        int x = zone.x + (zone.width - width) / 2;
        int y = zone.y + zone.height / 2 - zone.height / 12 + fm.getAscent() / 2;

        g2.setColor(new Color(0, 0, 0, 110));
        g2.fillRoundRect(x - 22, y - fm.getAscent() - 14, width + 44, fm.getHeight() + 26, 26, 26);
        g2.setColor(new Color(255, 255, 255, 35));
        g2.drawRoundRect(x - 22, y - fm.getAscent() - 14, width + 44, fm.getHeight() + 26, 26, 26);
        g2.setColor(style.getDigitalColor());
        g2.drawString(text, x, y);

        if (style.getDisplayMode() == DisplayMode.BOTH) {
            Font small = new Font("SansSerif", Font.PLAIN, Math.max(14, fontSize / 4));
            g2.setFont(small);
            String label = now.format(DateTimeFormatter.ofPattern("ss 'sec'"));
            g2.setColor(new Color(190, 210, 255));
            g2.drawString(label, zone.x + zone.width / 2 - g2.getFontMetrics().stringWidth(label) / 2, y + 34);
        }
        g2.setFont(old);
    }

    private void paintMiniSecondDial(Graphics2D g2, Rectangle zone, WatchStyle style, LocalDateTime now) {
        int size = zone.width / 4;
        int x = zone.x + zone.width / 2 - size / 2;
        int y = zone.y + zone.height - size - 28;
        g2.setColor(new Color(8, 8, 12, 150));
        g2.fillOval(x, y, size, size);
        g2.setColor(new Color(255, 255, 255, 170));
        g2.drawOval(x, y, size, size);

        int cx = x + size / 2;
        int cy = y + size / 2;
        int radius = size / 2 - 10;
        for (int i = 0; i < 12; i++) {
            double angle = Math.toRadians(i * 30 - 90);
            int x1 = cx + (int) (Math.cos(angle) * (radius - 6));
            int y1 = cy + (int) (Math.sin(angle) * (radius - 6));
            int x2 = cx + (int) (Math.cos(angle) * radius);
            int y2 = cy + (int) (Math.sin(angle) * radius);
            g2.draw(new Line2D.Double(x1, y1, x2, y2));
        }
        double secondAngle = Math.toRadians(now.getSecond() * 6 - 90);
        drawHand(g2, cx, cy, radius - 4, secondAngle, style.getSecondHandColor(), 2f);
        g2.fill(new Ellipse2D.Double(cx - 3, cy - 3, 6, 6));
    }

    private void paintDigitalSeconds(Graphics2D g2, Rectangle zone, WatchStyle style, LocalDateTime now) {
        String text = "Sec " + String.format("%02d", Integer.valueOf(now.getSecond()));
        Font old = g2.getFont();
        g2.setFont(new Font("SansSerif", Font.BOLD, Math.max(14, style.getDigitalFontSize() / 3)));
        FontMetrics fm = g2.getFontMetrics();
        int width = fm.stringWidth(text);
        int x = zone.x + (zone.width - width) / 2;
        int y = zone.y + zone.height - 42;
        g2.setColor(new Color(0, 0, 0, 120));
        g2.fillRoundRect(x - 12, y - fm.getAscent() - 6, width + 24, fm.getHeight() + 12, 14, 14);
        g2.setColor(style.getSecondHandColor());
        g2.drawString(text, x, y);
        g2.setFont(old);
    }

    private void paintOverlays(Graphics2D g2, Rectangle zone, LocalDateTime now) {
        this.elementBounds.clear();
        for (OverlayElement element : this.model.getElements()) {
            Rectangle rect = element.draw(g2, zone, this.model, now);
            if (rect != null) {
                this.elementBounds.put(element.getName(), rect);
            }
        }
    }

    private void paintCaseBorder(Graphics2D g2, Rectangle zone, CaseShape caseShape) {
        Stroke old = g2.getStroke();
        g2.setStroke(new BasicStroke(7f));
        g2.setColor(new Color(205, 210, 218));
        if (caseShape == CaseShape.SQUARE) {
            int arc = Math.max(26, zone.width / 5);
            g2.draw(new RoundRectangle2D.Double(zone.x, zone.y, zone.width, zone.height, arc, arc));
            g2.setColor(new Color(255, 255, 255, 60));
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(new RoundRectangle2D.Double(zone.x + 8, zone.y + 8, zone.width - 16, zone.height - 16,
                    arc - 8, arc - 8));
        } else {
            g2.draw(new Ellipse2D.Double(zone.x, zone.y, zone.width, zone.height));
        }
        g2.setStroke(old);
    }

    private void paintHelp(Graphics2D g2) {
        g2.setColor(new Color(240, 240, 240));
        g2.setFont(new Font("SansSerif", Font.PLAIN, 13));
        g2.drawString("Astuce : glisser-déposer les éléments optionnels sur la montre.", 14, getHeight() - 14);
    }
}
