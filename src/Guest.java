import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a registered guest and enforces a maximum cap on simultaneous bookings.
 */
public class Guest {
    private static final int MAX_ACTIVE_BOOKINGS = 3;

    private final String personalId;
    private String fullName;
    private final List<Accommodation> activeBookings;

    public Guest(String personalId, String fullName) {
        if (personalId == null || personalId.isBlank()) {
            throw new IllegalArgumentException("Guest personal ID must not be blank.");
        }
        setFullName(fullName);
        this.personalId = personalId.trim().toUpperCase();
        this.activeBookings = new ArrayList<>();
    }

    public String getPersonalId() {
        return personalId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Guest full name must not be blank.");
        }
        this.fullName = fullName.trim();
    }

    public List<Accommodation> getActiveBookings() {
        return new ArrayList<>(activeBookings);
    }

    public void addBooking(Accommodation unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Accommodation must not be null.");
        }
        if (activeBookings.size() >= MAX_ACTIVE_BOOKINGS) {
            throw new IllegalStateException(
                    "Guest has reached the maximum limit of " + MAX_ACTIVE_BOOKINGS + " active bookings.");
        }
        if (activeBookings.contains(unit)) {
            throw new IllegalStateException("Guest already holds booking for unit " + unit.getUnitCode() + ".");
        }
        activeBookings.add(unit);
    }

    public void removeBooking(Accommodation unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Accommodation must not be null.");
        }
        if (!activeBookings.remove(unit)) {
            throw new IllegalStateException(
                    "Guest does not have an active booking for unit " + unit.getUnitCode() + ".");
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Guest other)) {
            return false;
        }
        return personalId.equals(other.personalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(personalId);
    }

    @Override
    public String toString() {
        return fullName + " [" + personalId + "] (" + activeBookings.size() + " active)";
    }
}
