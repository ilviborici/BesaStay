import java.util.Objects;

/**
 * Represents major Albanian hospitality destinations along with their
 * localized display names and base nightly rates in Albanian Lek (ALL).
 */
public enum TouristRegion {
    THETH("Theth, Shkodër", 6_500.0),
    BERAT("Mangalem, Berat", 5_000.0),
    GJIROKASTER("Pazari i Vjetër, Gjirokastër", 5_500.0),
    KSAMIL("Ksamil, Sarandë", 8_500.0);

    private final String displayName;
    private final double baseNightlyRateAll;

    TouristRegion(String displayName, double baseNightlyRateAll) {
        if (displayName == null || displayName.isBlank()) {
            throw new IllegalArgumentException("Region display name must not be blank.");
        }
        if (baseNightlyRateAll <= 0) {
            throw new IllegalArgumentException("Nightly rate must be positive.");
        }
        this.displayName = displayName;
        this.baseNightlyRateAll = baseNightlyRateAll;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getBaseNightlyRateAll() {
        return baseNightlyRateAll;
    }

    /**
     * Returns a seasonal hospitality highlight for each destination using a switch expression.
     */
    public String getSeasonalHighlight() {
        return switch (this) {
            case THETH -> "Accursed Mountains trails & alpine stone guesthouses";
            case BERAT -> "UNESCO Ottoman architecture & Osumi valley views";
            case GJIROKASTER -> "Historic stone bazaar & hilltop fortress stays";
            case KSAMIL -> "Ionian Riviera beaches & island boat excursions";
        };
    }

    @Override
    public String toString() {
        return displayName + " (" + Math.round(baseNightlyRateAll) + " ALL/night)";
    }
}
