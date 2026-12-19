package montre.model;

import java.awt.Color;
import java.io.Serializable;

/**
 * Style visuel de la montre.
 */
public class WatchStyle implements Serializable {
    private static final long serialVersionUID = 1L;

    private CaseShape caseShape;
    private int size;
    private DisplayMode displayMode;
    private SecondDisplayMode secondDisplayMode;
    private DateDisplayMode dateDisplayMode;
    private Color handColor;
    private Color secondHandColor;
    private Color digitalColor;
    private int digitalFontSize;
    private String digitalFontFamily;
    private final BackgroundStyle backgroundStyle;

    public WatchStyle() {
        this.caseShape = CaseShape.SQUARE;
        this.size = 360;
        this.displayMode = DisplayMode.DIGITAL;
        this.secondDisplayMode = SecondDisplayMode.NONE;
        this.dateDisplayMode = DateDisplayMode.DAY_MONTH;
        this.handColor = new Color(240, 240, 240);
        this.secondHandColor = new Color(255, 140, 70);
        this.digitalColor = new Color(250, 250, 250);
        this.digitalFontSize = 74;
        this.digitalFontFamily = "SansSerif";
        this.backgroundStyle = new BackgroundStyle();
        this.backgroundStyle.setMode(BackgroundMode.GRADIENT);
        this.backgroundStyle.setPrimaryColor(new Color(8, 8, 10));
        this.backgroundStyle.setSecondaryColor(new Color(25, 25, 35));
    }

    public CaseShape getCaseShape() {
        return caseShape;
    }

    public void setCaseShape(CaseShape caseShape) {
        this.caseShape = caseShape;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        if (size < 180) {
            this.size = 180;
        } else if (size > 500) {
            this.size = 500;
        } else {
            this.size = size;
        }
    }

    public DisplayMode getDisplayMode() {
        return displayMode;
    }

    public void setDisplayMode(DisplayMode displayMode) {
        this.displayMode = displayMode;
    }

    public SecondDisplayMode getSecondDisplayMode() {
        return secondDisplayMode;
    }

    public void setSecondDisplayMode(SecondDisplayMode secondDisplayMode) {
        this.secondDisplayMode = secondDisplayMode;
    }

    public DateDisplayMode getDateDisplayMode() {
        return dateDisplayMode;
    }

    public void setDateDisplayMode(DateDisplayMode dateDisplayMode) {
        this.dateDisplayMode = dateDisplayMode;
    }

    public Color getHandColor() {
        return handColor;
    }

    public void setHandColor(Color handColor) {
        this.handColor = handColor;
    }

    public Color getSecondHandColor() {
        return secondHandColor;
    }

    public void setSecondHandColor(Color secondHandColor) {
        this.secondHandColor = secondHandColor;
    }

    public Color getDigitalColor() {
        return digitalColor;
    }

    public void setDigitalColor(Color digitalColor) {
        this.digitalColor = digitalColor;
    }

    public int getDigitalFontSize() {
        return digitalFontSize;
    }

    public void setDigitalFontSize(int digitalFontSize) {
        if (digitalFontSize < 12) {
            this.digitalFontSize = 12;
        } else if (digitalFontSize > 72) {
            this.digitalFontSize = 72;
        } else {
            this.digitalFontSize = digitalFontSize;
        }
    }

    public String getDigitalFontFamily() {
        return digitalFontFamily;
    }

    public void setDigitalFontFamily(String digitalFontFamily) {
        this.digitalFontFamily = digitalFontFamily;
    }

    public BackgroundStyle getBackgroundStyle() {
        return backgroundStyle;
    }
}
