package montre.model;

/**
 * Format de date.
 */
public enum DateDisplayMode {
    NONE("Aucune"),
    SHORT("dd/MM/yyyy"),
    DAY_MONTH("EEE dd MMM"),
    LONG("EEEE dd MMMM yyyy");

    private final String label;

    DateDisplayMode(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
