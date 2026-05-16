import java.util.ArrayList;
import java.util.Scanner;

class HotelRoom {

    private int roomNumber;
    private String customerName;
    private int days;
    private double bill;

    // Constructor
    HotelRoom(int roomNumber, String customerName, int days) {
        this.roomNumber = roomNumber;
        this.customerName = customerName;
        this.days = days;
        this.bill = days * 2000; // Room rent per day
    }

    // Display Method
    public void displayDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Days Stayed: " + days);
        System.out.println("Total Bill: " + bill);
        System.out.println("---------------------------");
    }

    public int getRoomNumber() {
        return roomNumber;
    }
}

public class HotelManagementSystem {

    public static void main(String[] args) {

        ArrayList<HotelRoom> rooms = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== Hotel Management System =====");
            System.out.println("1. Book Room");
            System.out.println("2. Display Customer Details");
            System.out.println("3. Search Room");
            System.out.println("4. Checkout Customer");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();

                    rooms.add(new HotelRoom(roomNo, name, days));

                    System.out.println("Room Booked Successfully!");
                    break;

                case 2:

                    if(rooms.isEmpty()) {
                        System.out.println("No Customer Records Found!");
                    }
                    else {
                        for(HotelRoom r : rooms) {
                            r.displayDetails();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Room Number to Search: ");
                    int searchRoom = sc.nextInt();

                    boolean found = false;

                    for(HotelRoom r : rooms) {

                        if(r.getRoomNumber() == searchRoom) {
                            r.displayDetails();
                            found = true;
                        }
                    }

                    if(!found) {
                        System.out.println("Room Not Found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Room Number for Checkout: ");
                    int checkoutRoom = sc.nextInt();

                    boolean removed = rooms.removeIf(r -> r.getRoomNumber() == checkoutRoom);

                    if(removed) {
                        System.out.println("Customer Checked Out Successfully!");
                    }
                    else {
                        System.out.println("Room Not Found!");
                    }

                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while(choice != 5);

        sc.close();
    }
}