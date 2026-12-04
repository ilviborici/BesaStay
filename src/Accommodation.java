import java.util.Objects;

/**
 * Abstract base class representing a bookable guesthouse unit in Albania.
 * Protects unit identity and occupancy state invariants.
 */
public abstract class Accommodation {
    private final String unitCode;
    private final String name;
    private final TouristRegion region;
    private boolean occupied;

    protected Accommodation(String unitCode, String name, TouristRegion region) {
        if (unitCode == null || unitCode.isBlank()) {
            throw new IllegalArgumentException("Unit code must not be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Accommodation name must not be blank.");
        }
        if (region == null) {
            throw new IllegalArgumentException("Tourist region must not be null.");
        }
        this.unitCode = unitCode.trim().toUpperCase();
        this.name = name.trim();
        this.region = region;
        this.occupied = false;
    }

    public String getUnitCode() {
        return unitCode;
    }

    public String getName() {
        return name;
    }

    public TouristRegion getRegion() {
        return region;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void markOccupied() {
        if (occupied) {
            throw new IllegalStateException("Unit " + unitCode + " is already occupied.");
        }
        this.occupied = true;
    }

    public void markAvailable() {
        if (!occupied) {
            throw new IllegalStateException("Unit " + unitCode + " is already available.");
        }
        this.occupied = false;
    }

    /**
     * Calculates the total stay price in Albanian Lek (ALL) for the given number of nights.
     */
    public abstract double calculateStayPrice(int nights);

    /**
     * Returns a concise summary of unit-specific amenities.
     */
    public abstract String describeFeatures();

    protected void validateNights(int nights) {
        if (nights < 1) {
            throw new IllegalArgumentException("Stay duration must be at least 1 night.");
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Accommodation other)) {
            return false;
        }
        return unitCode.equals(other.unitCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(unitCode);
    }

    @Override
    public String toString() {
        String status = occupied ? "Occupied" : "Available";
        return String.format("[%s] %s (%s) - %s", unitCode, name, region.getDisplayName(), status);
    }
}
