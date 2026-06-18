package HotelReservationSystem;

import java.io.*;
import java.util.HashSet;

public class BookingManager {

    static HashSet<String> bookedRooms = new HashSet<>();

    // Check room availability
    public static boolean isRoomAvailable(String room) {
        return !bookedRooms.contains(room);
    }

    // Mark room booked
    public static void bookRoom(String room) {
        bookedRooms.add(room);
    }

    // Cancel booking
    public static void cancelRoom(String room) {
        bookedRooms.remove(room);
    }

    // Save booking to file
    public static void saveBooking(String customer, String room,
                                   String checkIn, String checkOut,
                                   int bill, String payment) {
        try {
            FileWriter fw = new FileWriter("bookings.txt", true);

            fw.write(customer + "," + room + "," +
                    checkIn + "," + checkOut + "," +
                    bill + "," + payment + "\n");

            fw.close();
        } catch (IOException e) {
            System.out.println("File error");
        }
    }

    // Calculate total bill by days
    public static int calculateBill(int pricePerDay,
                                    int checkInDay,
                                    int checkOutDay) {

        int days = checkOutDay - checkInDay;

        if (days <= 0) days = 1;

        return days * pricePerDay;
    }
}