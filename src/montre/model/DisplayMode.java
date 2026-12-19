package montre.model;

/**
 * Type d'affichage principal.
 */
public enum DisplayMode {
    ANALOG("Analogique"),
    DIGITAL("Numérique"),
    BOTH("Mixte");

    private final String label;

    DisplayMode(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
