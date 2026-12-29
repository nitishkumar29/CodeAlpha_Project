
import java.util.Scanner;

public class Hotel_Reservation_System {

    static Scanner SC = new Scanner(System.in);
    static int[] roomNumbers = { 101, 102, 103, 104, 105 };
    static String[] roomTypes = { "Standard", "Deluxe", "Suite", "Standard", "Deluxe" };
    static boolean[] roomAvailability = { true, true, true, true, true };
    static String[] customerDetails = new String[roomNumbers.length];
    static int[] bookingIds = new int[roomNumbers.length];
    static int nextBookingId = 1001;
    static int n = roomNumbers.length;

    public static void main(String[] args) {

        header();
        int x;
        do {
            x = menu();
            switch (x) {

                case 1:
                    viewallrooms();
                    break;

                case 2:
                    searchAvailableRooms();
                    break;

                case 3:
                    bookRoom();
                    break;

                case 4:

                    viewBookingDetails();
                    break;

                case 5:

                    cancelReservation();

                    break;

                case 6:
                    System.out.println();
                    System.out.println("Thank you for visiting! ");
                    break;

                default:
                    System.out.println();
                    System.out.println("Please enter a correct number");
            }
        } while (x != 6);

    }

    static void header() {
        System.out.println("========================================");
        System.out.println("   HOTEL RESERVATION SYSTEM");
        System.out.println("========================================");
        System.out.println("");
        System.out.println("      Welcome to Our Hotel");
        System.out.println("    Your Comfort, Our Priority");
        System.out.println("");
    }

    static int menu() {

        int n;

        while (true) {
            System.out.println();
            System.out.println("--------------- MAIN MENU ---------------");
            System.out.println("1. View All Rooms");
            System.out.println("2. Search Available Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. View Booking Details");
            System.out.println("5. Cancel Reservation");
            System.out.println("6. Exit");
            System.out.println("------------------------------------------");
            System.out.print("Enter your choice: ");
            if (SC.hasNextInt()) {
                n = SC.nextInt();
                return n;

            } else {
                SC.nextLine();
                System.out.println("Please choose a valid number");
                continue;
            }

        }

    }

    static void viewallrooms() {

        System.out.println("----- ALL HOTEL ROOMS -----");
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.println("Room Number: " + roomNumbers[i] + " | Type : " + roomTypes[i] + " | "+"Available: "
                    + roomAvailability[i]);
        }
    }

    static void searchAvailableRooms() {

        System.out.println();
        System.out.println("----- AVAILABLE ROOMS -----");

        boolean flag0 = true;
        for (int i = 0; i < n; i++) {

            if (roomAvailability[i]) {

                flag0 = false;
                System.out.println();
                System.out.println("Room Number: " + roomNumbers[i] + " | Type: " + roomTypes[i]);
            }
        }
        if (flag0) {
            System.out.println();
            System.out.println("No rooms available.");
        }
    }

    static void bookRoom() {

        System.out.println("");
        System.out.print("Enter Room Number to book: ");
        if (SC.hasNextInt()) {
            int room = SC.nextInt();
            SC.nextLine();

            boolean flag = true;
            for (int i = 0; i < n; i++) {

                if (roomNumbers[i] == room) {

                    flag = false;
                    if (roomAvailability[i]) {

                        while (true) {
                            System.out.print("Enter Your Name :");
                            String name = SC.nextLine();

                            if (name.isBlank()) {

                                System.out.println("Please enter your name.");

                                continue;
                            } else {

                                int id = nextBookingId;
                                bookingIds[i] = id;
                                nextBookingId++;

                                System.out.println("");
                                System.err.println("--------------------------------");
                                System.out.println("Room booked successfully!");
                                System.out.println("Booking ID: " + bookingIds[i]);
                                System.out.println("Room Number :" + roomNumbers[i]);
                                System.out.println("Room Type :" + roomTypes[i]);
                                System.out.println("Customer Name: " + name);
                                customerDetails[i] = name;
                                roomAvailability[i] = false;

                                break;
                            }
                        }
                    } else {
                        System.out.println();
                        System.out.println("Room " + roomNumbers[i] + " is already booked.");
                    }
                }
            }
            if (flag) {
                System.out.println("Invalid room number");
            }
        } else {
            SC.nextLine();
            System.out.println("Invalid Room number ");
        }

        System.out.println();
    }

    static void viewBookingDetails() {

        boolean flag2 = true;
        for (int i = 0; i < n; i++) {

            if (roomAvailability[i] == false) {
                flag2 = false;
                System.err.println("--------------------------------");
                System.out.println("Booking ID: " + bookingIds[i]);
                System.out.println("Room Number :" + roomNumbers[i] + " | Type :" + roomTypes[i]);
                System.out.println("Customer Name: " + customerDetails[i]);
                System.out.println("");
            }
        }
        if (flag2) {
            System.out.println("No bookings found");
        }
    }

    static void cancelReservation() {

        System.out.println("");

        while (true) {
            System.out.println("------ CANCEL RESERVATION ------");
            System.out.println("");
            System.out.println("1. Cancel using Room Number");
            System.out.println("2. Cancel using Booking ID");
            System.out.println("");
            System.out.print("Choose cancellation method:");

            if (SC.hasNextInt()) {
                int choice = SC.nextInt();

                switch (choice) {
                    case 1:
                        cancelwithRoom();
                        break;

                    case 2:
                        cancelwithID();
                        break;
                    default:
                        System.out.println();
                        System.out.println("Please select right option");
                        System.err.println();
                        continue;
                }
                break;

            } else {
                SC.nextLine();
                System.out.println("Invalid input.");
            }
        }

    }

    static void cancelwithRoom() {

        boolean flag3 = true;
        System.out.println("");
        System.out.print("Enter Room Number to cancel:");

        if (SC.hasNextInt()) {
            int roomToCancel = SC.nextInt();
            System.out.println();

            for (int i = 0; i < n; i++) {
                if (roomNumbers[i] == roomToCancel) {

                    if (!roomAvailability[i]) {

                        roomAvailability[i] = true;
                        System.err.println("--------------------------------");
                        System.out.println("Reservation cancelled successfully!");
                        System.out.println("Room Number :" + roomNumbers[i]);
                        System.out.println("Booking ID: " + bookingIds[i]);
                        System.out.println("Customer Name :" + customerDetails[i]);
                        customerDetails[i] = null;
                        bookingIds[i] = 0;
                        System.out.println("");
                    } else {
                        System.out.println("Room " + roomNumbers[i] + " has no active booking.");
                    }

                    flag3 = false;
                    break;
                }
            }
            if (flag3) {
                System.out.println("Invalid room number.");
            }
        } else {
            SC.nextLine();
            System.out.println("Enter a Valid Room  Number....");
        }
    }

    static void cancelwithID() {

        boolean flag4 = true;
        System.out.println("");
        System.out.print("Enter Booking ID to cancel: ");

        if (SC.hasNextInt()) {
            int bookid = SC.nextInt();
            System.out.println();

            for (int i = 0; i < n; i++) {
                if ((bookingIds[i] == bookid) && (bookid > 0)) {

                    if (!roomAvailability[i]) {

                        roomAvailability[i] = true;
                        System.err.println("--------------------------------");
                        System.out.println("Reservation cancelled successfully!");
                        System.out.println("Booking ID :" + bookingIds[i]);
                        System.out.println("Room Number :" + roomNumbers[i]);
                        customerDetails[i] = null;
                        bookingIds[i] = 0;
                        System.out.println("");
                    }
                    flag4 = false;
                    break;
                }
            }
            if (flag4) {
                System.out.println("Invalid Booking ID or no active reservation found.");
            }

            System.out.println("");
        } else {
            SC.nextLine();
            System.out.println("Please Enter a Valid Booking Id...");
        }
    }

}
