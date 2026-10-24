
import java.util.Scanner;
//import jdk.jshell.spi.ExecutionControl;

public class Hotel_Reservation_System {

    static Scanner SC = new Scanner(System.in);
    static int[] roomNumbers = {101, 102, 103, 104, 105};
    static String[] roomTypes = {"Standard", "Deluxe", "Suite", "Standard", "Deluxe"};
    static boolean[] roomAvailability = {true, true, true, true, true};
    static String[] customerDetatails=new String[roomNumbers.length];

    static int n=roomNumbers.length;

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
                    System.out.println(" Thank you for visiting! ");
                    break;

                default:
                    System.out.println("Plese enter correct number ");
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

        System.out.println("--------------- MAIN MENU ---------------");
        System.out.println("1. View All Rooms");
        System.out.println("2. Search Available Rooms");
        System.out.println("3. Book a Room");
        System.out.println("4. View Booking Details");
        System.out.println("5. Cancel Reservation");
        System.out.println("6. Exit");
        System.out.println("------------------------------------------");
        System.out.print("Enter your choice: ");
        int n = SC.nextInt();

        return n;
    }

    static void viewallrooms(){
        
         System.out.println("----- ALL HOTEL ROOMS -----");

                    for (int i = 0; i < n; i++) {
                        System.out.println("Room Number: " + roomNumbers[i] + " | Type : " + roomTypes[i] + " | Available: " + roomAvailability[i]);
                    }
    }

    static void searchAvailableRooms(){

         System.out.println("----- AVAILABLE ROOMS -----");

                    for (int i = 0; i < n; i++) {

                        if (roomAvailability[i]) {
                            System.out.println("Room Number: " + roomNumbers[i] + " | Type: " + roomTypes[i]);
                        }
                    }
    }

    static void bookRoom(){

         System.out.println("Enter Room Number to book: ");
                    int room = SC.nextInt();
                    SC.nextLine();

        
                

                    boolean flag = true;
                    for (int i = 0; i <n; i++) {

                        if (roomNumbers[i] == room) {

                            flag = false;
                            if (roomAvailability[i]) {

                                System.out.println("Enter Your Name :");
                                String name=SC.nextLine();

                                System.out.println("Room booked successfully!");
                                System.out.println("Room Number :" + roomNumbers[i]);
                                System.out.println("Room Type :" + roomTypes[i]);
                                System.out.println("Customer Name: "+name);
                                customerDetatails[i]=name;
                                roomAvailability[i] = false;

                                break;
                            } else {
                                System.out.println("Room " + roomNumbers[i] + " is already booked.");
                            }
                        }
                    }
                    if (flag) {
                        System.out.println("Invalid room number");
                    }
    }

    static void viewBookingDetails(){

        boolean flag2=true;
                    for(int i=0;i<n;i++){

                        if(roomAvailability[i]==false){
                            flag2=false;
                            System.out.println("Room Number :"+roomNumbers[i]+" | Type :"+roomTypes[i]);
                            System.out.println("Customer Name: "+customerDetatails[i]);
                        }
                    }
                     if (flag2) {
                        System.out.println("No bookings found");
                    }
    }

    static void cancelReservation(){

           boolean flag3=true;
                    System.out.println("Enter Room Number to cancel:");
                    int cencel=SC.nextInt();

                    for(int i=0;i<n;i++){
                        if(roomNumbers[i]==cencel){

                            if(!roomAvailability[i]){

                                roomAvailability[i]=true;
                                System.out.println("Reservation cancelled successfully!");
                                System.out.println("Room Number :"+roomNumbers[i]);
                                customerDetatails[i]=null;
                            }else{
                                System.out.println("Room "+roomNumbers[i]+" has no active booking.");
                            }
                            

                            flag3=false;
                            break;
                        }
                    }if(flag3){
                        System.out.println("Invalid room number.");
                    }
    }



}

