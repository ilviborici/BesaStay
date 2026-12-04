import java.util.List;
import java.util.Scanner;

/**
 * Console user interface for BesaStay.
 * Owns all System.in / System.out interactions and delegates domain rules to GuesthouseManager.
 */
public class BesaStayConsole {
    private static final String DIVIDER =
            "+--------+-------------------------------+------------------------------+------------------------------------------+-----------+--------------+";
    private static final String HEADER_FORMAT =
            "| %-6s | %-29s | %-28s | %-40s | %-9s | %12s |%n";
    private static final String ROW_FORMAT =
            "| %-6s | %-29s | %-28s | %-40s | %-9s | %8.0f ALL |%n";

    private final GuesthouseManager manager;
    private final Scanner scanner;

    public BesaStayConsole(GuesthouseManager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("GuesthouseManager must not be null.");
        }
        this.manager = manager;
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String rawInput = scanner.nextLine().trim();
            int choice = parseIntSafe(rawInput, -1);

            switch (choice) {
                case 1 -> listAccommodations();
                case 2 -> handleBooking();
                case 3 -> handleCheckOut();
                case 4 -> handleShowGuestBookings();
                case 5 -> handleEstimateRevenue();
                case 0 -> {
                    running = false;
                    System.out.println("Mirupafshim! Faleminderit që përdorët BesaStay.");
                }
                default -> System.out.println("[!] Invalid choice. Please enter a number between 0 and 5.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("======================================================");
        System.out.println("         BESASTAY — ALBANIAN GUESTHOUSE SYSTEM        ");
        System.out.println("======================================================");
        System.out.println("  1. List all accommodations");
        System.out.println("  2. Book an accommodation");
        System.out.println("  3. Check out a guest");
        System.out.println("  4. Show a guest's active bookings");
        System.out.println("  5. Estimate total revenue for N nights");
        System.out.println("  0. Exit");
        System.out.println("------------------------------------------------------");
        System.out.print("Choose an option: ");
    }

    private void listAccommodations() {
        List<Accommodation> units = manager.getUnits();
        if (units.isEmpty()) {
            System.out.println("No accommodations registered.");
            return;
        }
        System.out.println();
        System.out.println(DIVIDER);
        System.out.printf(HEADER_FORMAT, "Code", "Property Name", "Region", "Details", "Status", "1-Night Rate");
        System.out.println(DIVIDER);
        for (Accommodation unit : units) {
            String status = unit.isOccupied() ? "Occupied" : "Available";
            double oneNightPrice = unit.calculateStayPrice(1);
            System.out.printf(
                    ROW_FORMAT,
                    unit.getUnitCode(),
                    unit.getName(),
                    unit.getRegion().getDisplayName(),
                    unit.describeFeatures(),
                    status,
                    oneNightPrice);
        }
        System.out.println(DIVIDER);
    }

    private void handleBooking() {
        printRegisteredGuests();
        System.out.print("Enter guest ID (e.g., G01): ");
        String guestId = scanner.nextLine().trim();
        System.out.print("Enter unit code (e.g., TH-01): ");
        String unitCode = scanner.nextLine().trim();
        System.out.println("-> " + manager.bookUnit(guestId, unitCode));
    }

    private void handleCheckOut() {
        printRegisteredGuests();
        System.out.print("Enter guest ID (e.g., G01): ");
        String guestId = scanner.nextLine().trim();
        System.out.print("Enter unit code (e.g., TH-01): ");
        String unitCode = scanner.nextLine().trim();
        System.out.println("-> " + manager.checkOutUnit(guestId, unitCode));
    }

    private void handleShowGuestBookings() {
        printRegisteredGuests();
        System.out.print("Enter guest ID (e.g., G01): ");
        String guestId = scanner.nextLine().trim();
        Guest guest = manager.findGuest(guestId);
        if (guest == null) {
            System.out.println("[!] Guest not found.");
            return;
        }
        List<Accommodation> bookings = guest.getActiveBookings();
        System.out.println("Guest: " + guest.getFullName() + " (" + guest.getPersonalId() + ")");
        if (bookings.isEmpty()) {
            System.out.println("  No active bookings.");
            return;
        }
        for (Accommodation unit : bookings) {
            System.out.printf("  * [%s] %s — %s (%s)%n",
                    unit.getUnitCode(),
                    unit.getName(),
                    unit.getRegion().getDisplayName(),
                    unit.describeFeatures());
        }
    }

    private void handleEstimateRevenue() {
        System.out.print("Enter number of nights: ");
        String rawNights = scanner.nextLine().trim();
        int nights = parseIntSafe(rawNights, -1);
        if (nights < 1) {
            System.out.println("[!] Please enter a valid positive integer for nights.");
            return;
        }
        System.out.println();
        for (Accommodation unit : manager.getUnits()) {
            System.out.printf("  - [%s] %-28s : %,10.0f ALL%n",
                    unit.getUnitCode(),
                    unit.getName(),
                    unit.calculateStayPrice(nights));
        }
        double totalAll = manager.estimateTotalRevenue(nights);
        System.out.println("------------------------------------------------------");
        System.out.printf("Total estimated revenue (%d night(s)): %,10.0f ALL%n", nights, totalAll);
    }

    private void printRegisteredGuests() {
        List<Guest> guests = manager.getGuests();
        if (!guests.isEmpty()) {
            StringBuilder summary = new StringBuilder("Registered guests: ");
            for (int i = 0; i < guests.size(); i++) {
                Guest g = guests.get(i);
                summary.append(g.getPersonalId()).append(" (").append(g.getFullName()).append(")");
                if (i < guests.size() - 1) {
                    summary.append(", ");
                }
            }
            System.out.println(summary);
        }
    }

    private int parseIntSafe(String text, int fallback) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }
}
