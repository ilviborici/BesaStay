/**
 * Traditional stone or heritage guesthouse room (bujtinë).
 * Applies a 10% extended-stay discount for bookings of 5 or more nights.
 */
public class GuesthouseRoom extends Accommodation {
    private static final int MIN_BEDS = 1;
    private static final int MAX_BEDS = 6;
    private static final int EXTENDED_STAY_THRESHOLD = 5;
    private static final double EXTENDED_STAY_DISCOUNT = 0.90;

    private final int bedCount;

    public GuesthouseRoom(String unitCode, String name, TouristRegion region, int bedCount) {
        super(unitCode, name, region);
        if (bedCount < MIN_BEDS || bedCount > MAX_BEDS) {
            throw new IllegalArgumentException(
                    "Bed count must be between " + MIN_BEDS + " and " + MAX_BEDS + ".");
        }
        this.bedCount = bedCount;
    }

    public int getBedCount() {
        return bedCount;
    }

    @Override
    public double calculateStayPrice(int nights) {
        validateNights(nights);
        double subtotal = getRegion().getBaseNightlyRateAll() * nights;
        if (nights >= EXTENDED_STAY_THRESHOLD) {
            return subtotal * EXTENDED_STAY_DISCOUNT;
        }
        return subtotal;
    }

    @Override
    public String describeFeatures() {
        String label = (bedCount == 1) ? "1 bed" : bedCount + " beds";
        return "Guesthouse Room (" + label + ", 10% off 5+ nights)";
    }
}
