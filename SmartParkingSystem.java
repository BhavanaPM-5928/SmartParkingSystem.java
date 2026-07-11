import java.util.Scanner;

public class SmartParkingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] parkingSlots = new String[10];

        while (true) {

            System.out.println("\n===== SMART PARKING SYSTEM =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. View Parking Status");
            System.out.println("4. Available Slots");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Vehicle Number: ");
                    String vehicle = sc.nextLine();

                    boolean parked = false;

                    for (int i = 0; i < parkingSlots.length; i++) {

                        if (parkingSlots[i] == null) {

                            parkingSlots[i] = vehicle;

                            System.out.println("Vehicle Parked!");
                            System.out.println("Parking Slot: " + (i + 1));

                            parked = true;
                            break;
                        }
                    }

                    if (!parked) {
                        System.out.println("Parking Full!");
                    }

                    break;

                case 2:

                    System.out.print("Enter Vehicle Number: ");
                    String remove = sc.nextLine();

                    boolean removed = false;

                    for (int i = 0; i < parkingSlots.length; i++) {

                        if (remove.equalsIgnoreCase(parkingSlots[i])) {

                            parkingSlots[i] = null;

                            System.out.println("Vehicle Removed!");
                            removed = true;
                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Vehicle Not Found!");
                    }

                    break;

                case 3:

                    System.out.println("\nParking Status");

                    for (int i = 0; i < parkingSlots.length; i++) {

                        if (parkingSlots[i] == null) {
                            System.out.println("Slot " + (i + 1) + " : Empty");
                        } else {
                            System.out.println("Slot " + (i + 1) + " : " + parkingSlots[i]);
                        }
                    }

                    break;

                case 4:

                    int available = 0;

                    for (String slot : parkingSlots) {

                        if (slot == null) {
                            available++;
                        }
                    }

                    System.out.println("Available Slots: " + available);

                    break;

                case 5:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
