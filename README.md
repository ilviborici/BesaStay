# BesaStay — Sprint 1

## What the program does
BesaStay is a console booking and property management system for Albanian guesthouses and cabins across Theth, Berat, Gjirokastër, and Ksamil. All state validation and booking invariants live inside the model classes, while `BesaStayConsole` handles terminal formatting and safe input parsing.


## Menu
1. **List all accommodations** — Displays unit code, name, region, room/cabin details, availability, and 1-night price in ALL.
2. **Book an accommodation** — Checks an available unit in for a registered guest.
3. **Check out a guest** — Releases an occupied unit from a guest and makes it available again.
4. **Show a guest's active bookings** — Lists every unit currently booked by a guest ID.
5. **Estimate total revenue for N nights** — Sums `calculateStayPrice(nights)` polymorphically across all units.
0. **Exit** — Exits the application.

