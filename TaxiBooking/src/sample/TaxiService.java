package sample;

import java.util.ArrayList;
import java.util.List;

public class TaxiService {

    List<Taxi> taxis;
    int bookingCounter = 1;

    public TaxiService(int taxiCount) {
        taxis = new ArrayList<>();
        for (int i = 1; i <= taxiCount; i++) {
            taxis.add(new Taxi(i));
        }
    }

    public void bookTaxi(int customerId, Location from,
                         Location to, int pickupTime) {

        Taxi allocatedTaxi = null;
        int minDistance = Integer.MAX_VALUE;

        for (Taxi taxi : taxis) {

            if (taxi.isAvailable(pickupTime)) {

                int distance = taxi.distanceTo(from);

                if (allocatedTaxi == null
                        || distance < minDistance
                        || (distance == minDistance
                        && taxi.totalEarnings < allocatedTaxi.totalEarnings)) {

                    allocatedTaxi = taxi;
                    minDistance = distance;
                }
            }
        }

        if (allocatedTaxi == null) {
            System.out.println("No taxi available. Booking rejected.");
            return;
        }

        int distanceBetween =
                Math.abs(to.ordinal() - from.ordinal()) * 15;

        int travelTime =
                Math.abs(to.ordinal() - from.ordinal());

        int dropTime = pickupTime + travelTime;

        int amount = calculateFare(distanceBetween);

        Booking booking = new Booking(
                bookingCounter++,
                customerId,
                from,
                to,
                pickupTime,
                dropTime,
                amount
        );

        allocatedTaxi.assignBooking(booking);

        System.out.println("Taxi can be allotted.");
        System.out.println("Taxi-" + allocatedTaxi.taxiId + " is allotted.");
    }

    private int calculateFare(int distance) {
        if (distance <= 5)
            return 100;
        return 100 + (distance - 5) * 10;
    }

    public void displayTaxiDetails() {

        for (Taxi taxi : taxis) {

            if (!taxi.bookings.isEmpty()) {

                System.out.println("\nTaxi-" + taxi.taxiId
                        + "    Total Earnings: Rs. "
                        + taxi.totalEarnings);

                System.out.println("BookingID   CustomerID   From   To   PickupTime   DropTime   Amount");

                for (Booking b : taxi.bookings) {
                    System.out.println(
                            b.bookingId + "           "
                                    + b.customerId + "            "
                                    + b.from + "      "
                                    + b.to + "    "
                                    + b.pickupTime + "           "
                                    + b.dropTime + "         "
                                    + b.amount);
                }
            }
        }
    }
}