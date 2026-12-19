package montre.model;

/**
 * Mode de fond.
 */
public enum BackgroundMode {
    SOLID("Uni"),
    GRADIENT("Dégradé"),
    IMAGE("Image");

    private final String label;

    BackgroundMode(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
