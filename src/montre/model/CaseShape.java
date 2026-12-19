package montre.model;

/**
 * Forme du boîtier.
 */
public enum CaseShape {
    ROUND("Rond"),
    SQUARE("Carré");

    private final String label;

    CaseShape(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
