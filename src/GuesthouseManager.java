import java.util.ArrayList;
import java.util.List;

/**
 * Central aggregate owning all accommodations and guests.
 * Coordinates check-in, check-out, and polymorphic revenue estimation.
 */
public class GuesthouseManager {
    private final List<Accommodation> units;
    private final List<Guest> guests;

    public GuesthouseManager() {
        this.units = new ArrayList<>();
        this.guests = new ArrayList<>();
    }

    public void addUnit(Accommodation unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit must not be null.");
        }
        if (units.contains(unit)) {
            throw new IllegalArgumentException("Duplicate unit code: " + unit.getUnitCode());
        }
        units.add(unit);
    }

    public void addGuest(Guest guest) {
        if (guest == null) {
            throw new IllegalArgumentException("Guest must not be null.");
        }
        if (guests.contains(guest)) {
            throw new IllegalArgumentException("Duplicate guest ID: " + guest.getPersonalId());
        }
        guests.add(guest);
    }

    public List<Accommodation> getUnits() {
        return new ArrayList<>(units);
    }

    public List<Guest> getGuests() {
        return new ArrayList<>(guests);
    }

    public Guest findGuest(String personalId) {
        if (personalId == null || personalId.isBlank()) {
            return null;
        }
        String target = personalId.trim();
        for (Guest guest : guests) {
            if (guest.getPersonalId().equalsIgnoreCase(target)) {
                return guest;
            }
        }
        return null;
    }

    public Accommodation findUnit(String unitCode) {
        if (unitCode == null || unitCode.isBlank()) {
            return null;
        }
        String target = unitCode.trim();
        for (Accommodation unit : units) {
            if (unit.getUnitCode().equalsIgnoreCase(target)) {
                return unit;
            }
        }
        return null;
    }

    public String bookUnit(String personalId, String unitCode) {
        Guest guest = findGuest(personalId);
        if (guest == null) {
            return "Guest not found for ID: " + personalId;
        }
        Accommodation unit = findUnit(unitCode);
        if (unit == null) {
            return "Accommodation unit not found for code: " + unitCode;
        }
        if (unit.isOccupied()) {
            return "Unit " + unit.getUnitCode() + " is currently occupied.";
        }
        try {
            guest.addBooking(unit);
            unit.markOccupied();
            return "Booked '" + unit.getName() + "' (" + unit.getRegion().getDisplayName()
                    + ") for " + guest.getFullName() + ".";
        } catch (IllegalStateException ex) {
            return ex.getMessage();
        }
    }

    public String checkOutUnit(String personalId, String unitCode) {
        Guest guest = findGuest(personalId);
        if (guest == null) {
            return "Guest not found for ID: " + personalId;
        }
        Accommodation unit = findUnit(unitCode);
        if (unit == null) {
            return "Accommodation unit not found for code: " + unitCode;
        }
        try {
            guest.removeBooking(unit);
            unit.markAvailable();
            return "Checked out " + guest.getFullName() + " from '" + unit.getName() + "'.";
        } catch (IllegalStateException ex) {
            return ex.getMessage();
        }
    }

    public double estimateTotalRevenue(int nights) {
        if (nights < 1) {
            throw new IllegalArgumentException("Nights must be at least 1.");
        }
        double totalAll = 0.0;
        for (Accommodation unit : units) {
            totalAll += unit.calculateStayPrice(nights);
        }
        return totalAll;
    }
}
