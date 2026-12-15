# Project card

## Team
Team name: BesaStay

| Name | GitHub username |
|------|-----------------|
| Ilvi Borici | ilviborici |
| Klevis Halaj | klevishalaj |
| Fabio Banaj | fabiobanaj |
| Erlind Bashaj | erlindbashaj |

Repository: https://github.com/ilviborici/besastay

## The idea
What the program does, in two sentences:
BesaStay manages rooms and guest check-ins for a network of Albanian guesthouses (bujtina), calculating stay totals in ALL (Albanian Lek) by accommodation type and tourist region. Staff use the console menu to check room availability, book or check out guests, inspect a guest's active bookings, and estimate revenue across properties.

## Classes
Four to eight classes. Leave out the console class and main.

| Class | What it is responsible for, in one sentence |
|-------|---------------------------------------------|
| GuesthouseManager | Owns the list of accommodations and guests, and enforces booking and check-out rules. |
| Guest | Stores a guest's ID card/passport number, full name, and booked stays while enforcing stay limits. |
| Accommodation | Holds common unit details (code, title, region, occupancy status) and defines how total stay price in ALL is calculated. |
| GuesthouseRoom | Represents a traditional guesthouse room and calculates stay price with a 10% discount for stays of 5 or more nights. |
| AlpineCabin | Represents a mountain wooden cabin and calculates stay price with a fixed firewood and heating fee in ALL. |

## Relationships
- Hierarchy: abstract class Accommodation with subclasses GuesthouseRoom and AlpineCabin. The method each subclass does differently: calculateStayPrice(int nights).
- Owns a list: GuesthouseManager holds a List<Accommodation> and a List<Guest> and is the only class that registers units/guests or updates booking status.
- Enum: TouristRegion with the constants THETH, BERAT, GJIROKASTER, and KSAMIL, each carrying a display name and base nightly rate in ALL.

## Menu
At least four actions:
1. List all accommodations and availability
2. Book an accommodation for a guest
3. Check out a guest from an accommodation
4. Show a guest's current bookings
5. Estimate total revenue across all units for N nights

## Sprint 2
What the finished program will do that this version will not, in one sentence:
Sprint 2 will add real check-in/check-out calendar dates with seasonal summer/winter pricing, persist bookings to files, and replace the console menu with a graphical interface.

## Who builds what first
| Member | The part they build first |
|--------|---------------------------|
| Ilvi | Accommodation, GuesthouseRoom, AlpineCabin, BesaStayConsole and TouristRegion |
| Klevis Halaj | Guest, GuesthouseManager |
| Fabio, Erlind | Albanian sample data, and README.md |`


## What the program does
BesaStay is a console booking and property management tool for Albanian guesthouses and alpine cabins across Theth, Berat, Gjirokastër, and Ksamil. All pricing rules (in ALL), state validation, and booking invariants live inside the model classes, while BesaStayConsole handles user interaction and safe input parsing.

`