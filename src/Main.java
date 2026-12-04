/**
 * Entry point for BesaStay Sprint 1.
 * Initializes sample Albanian guesthouses and guests, then starts the console menu.
 */
public class Main {
    public static void main(String[] args) {
        GuesthouseManager manager = createSampleData();
        BesaStayConsole console = new BesaStayConsole(manager);
        console.run();
    }

    private static GuesthouseManager createSampleData() {
        GuesthouseManager manager = new GuesthouseManager();

        manager.addGuest(new Guest("G01", "Arben Hoxha"));
        manager.addGuest(new Guest("G02", "Elira Krasniqi"));
        manager.addGuest(new Guest("G03", "Dritan Leka"));

        manager.addUnit(new AlpineCabin("TH-01", "Bujtina e Alpeve Cabin", TouristRegion.THETH, true));
        manager.addUnit(new GuesthouseRoom("BR-01", "Kulla e Beratit Stone Room", TouristRegion.BERAT, 2));
        manager.addUnit(new GuesthouseRoom("GJ-01", "Sokaku i të Marrëve Suite", TouristRegion.GJIROKASTER, 3));
        manager.addUnit(new GuesthouseRoom("KS-01", "Vila Joniane Coastal Room", TouristRegion.KSAMIL, 2));

        // Pre-book one unit so option 4 (active bookings) works immediately on launch
        manager.bookUnit("G01", "BR-01");

        return manager;
    }
}
