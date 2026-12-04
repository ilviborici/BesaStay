/**
 * Mountain wooden cabin designed for highland stays.
 * Adds a flat firewood and heating fee when equipped with a hearth fireplace.
 */
public class AlpineCabin extends Accommodation {
    private static final double FIREWOOD_FEE_ALL = 1_500.0;

    private final boolean hasFireplace;

    public AlpineCabin(String unitCode, String name, TouristRegion region, boolean hasFireplace) {
        super(unitCode, name, region);
        this.hasFireplace = hasFireplace;
    }

    public boolean hasFireplace() {
        return hasFireplace;
    }

    @Override
    public double calculateStayPrice(int nights) {
        validateNights(nights);
        double subtotal = getRegion().getBaseNightlyRateAll() * nights;
        return hasFireplace ? subtotal + FIREWOOD_FEE_ALL : subtotal;
    }

    @Override
    public String describeFeatures() {
        return hasFireplace
                ? "Alpine Cabin (Fireplace +1,500 ALL flat)"
                : "Alpine Cabin (Standard heating)";
    }
}
