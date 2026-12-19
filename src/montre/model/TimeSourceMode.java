package montre.model;

/**
 * Source de temps pour la simulation.
 */
public enum TimeSourceMode {
    COMPUTER("Heure de l'ordinateur"),
    CUSTOM_START("Heure de départ choisie");

    private final String label;

    TimeSourceMode(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
