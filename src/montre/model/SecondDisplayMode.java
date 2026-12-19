package montre.model;

/**
 * Façon d'afficher les secondes.
 */
public enum SecondDisplayMode {
    NONE("Aucune"),
    MAIN_HAND("Trotteuse principale"),
    MINI_DIAL("Mini-cadran"),
    DIGITAL("Compteur numérique");

    private final String label;

    SecondDisplayMode(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
