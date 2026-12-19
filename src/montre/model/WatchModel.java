package montre.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Modèle principal de la montre.
 */
public class WatchModel implements Serializable {
    private static final long serialVersionUID = 1L;

    private final WatchStyle style;
    private final ArrayList<OverlayElement> elements;
    private TimeSourceMode timeSourceMode;
    private LocalDateTime customStartTime;

    public WatchModel() {
        this.style = new WatchStyle();
        this.elements = new ArrayList<OverlayElement>();
        this.timeSourceMode = TimeSourceMode.COMPUTER;
        this.customStartTime = LocalDateTime.of(2026, 4, 13, 10, 30, 0);
        this.elements.add(new DateElement(50, 12));
        this.elements.add(new HeartRateElement(80, 76));
        this.elements.add(new BatteryElement(86, 9));
        this.elements.add(new TemperatureElement(22, 76));
    }

    public WatchStyle getStyle() {
        return style;
    }

    public List<OverlayElement> getElements() {
        return Collections.unmodifiableList(this.elements);
    }

    public OverlayElement getElementByName(String name) {
        for (OverlayElement element : this.elements) {
            if (element.getName().equals(name)) {
                return element;
            }
        }
        return null;
    }

    public void replaceElement(OverlayElement updated) {
        for (int i = 0; i < this.elements.size(); i++) {
            if (this.elements.get(i).getName().equals(updated.getName())) {
                this.elements.set(i, updated);
                return;
            }
        }
        this.elements.add(updated);
    }

    public TimeSourceMode getTimeSourceMode() {
        return timeSourceMode;
    }

    public void setTimeSourceMode(TimeSourceMode timeSourceMode) {
        this.timeSourceMode = timeSourceMode;
    }

    public LocalDateTime getCustomStartTime() {
        return customStartTime;
    }

    public void setCustomStartTime(LocalDateTime customStartTime) {
        this.customStartTime = customStartTime;
    }
}
