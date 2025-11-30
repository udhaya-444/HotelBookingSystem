package com.example;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HotelDAO dao = new HotelDAO();

        while (true) {
            System.out.println("\n==== HOTEL BOOKING SYSTEM ====");
            System.out.println("1. Add Booking");
            System.out.println("2. View All Bookings");
            System.out.println("3. Update Checkout Time");
            System.out.println("4. Delete Booking");
            System.out.println("5. Search Booking By ID");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Guest Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter Room No: ");
                    int room = sc.nextInt();
                    dao.addBooking(name, room);
                    break;

                case 2:
                    List<HotelBooking> list = dao.getAllBookings();
                    System.out.println("\nID | Name | Room | Check-In | Check-Out");
                    for (HotelBooking b : list) {
                        System.out.println(b.getId() + " | " +
                                b.getGuestName() + " | " +
                                b.getRoomNo() + " | " +
                                b.getCheckinDate() + " | " +
                                b.getCheckoutDate());
                    }
                    break;

                case 3:
                    System.out.print("Enter Booking ID: ");
                    int id1 = sc.nextInt();
                    dao.updateCheckout(id1);
                    break;

                case 4:
                    System.out.print("Enter Booking ID to Delete: ");
                    int id2 = sc.nextInt();
                    dao.deleteBooking(id2);
                    break;

                case 5:
                    System.out.print("Enter Booking ID: ");
                    int id3 = sc.nextInt();
                    HotelBooking b = dao.getBookingById(id3);
                    if (b != null) {
                        System.out.println("\nBooking Found:");
                        System.out.println("ID: " + b.getId());
                        System.out.println("Name: " + b.getGuestName());
                        System.out.println("Room: " + b.getRoomNo());
                        System.out.println("Check-In: " + b.getCheckinDate());
                        System.out.println("Check-Out: " + b.getCheckoutDate());
                    } else {
                        System.out.println("No Booking Found!");
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
