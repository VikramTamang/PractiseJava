package RentalSystem;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RentalService rentalService = new RentalService();

        rentalService.addVehicle(
                new car(1, "Toyoto ", 500, true)
        );

        while(true){
            System.out.println("-----Vehicle Rental System---");
            System.out.println("1. View Vehicles");
            System.out.println("2. Rent Vehicle");
            System.out.println("3. Return Vehicle");
            System.out.println("4. Payment");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    rentalService.displayVehicles();
                    break;

                case 2:

                    System.out.print(
                            "Enter Vehicle ID: ");

                    int rentId = sc.nextInt();

                    rentalService.rentVehicle(rentId);
                    break;

                case 3:

                    System.out.print(
                            "Enter Vehicle ID: ");

                    int returnId = sc.nextInt();

                    rentalService.returnVehicle(returnId);
                    break;

                case 4:

                    System.out.print(
                            "Enter Amount: ");

                    double amount = sc.nextDouble();

                    System.out.println(
                            "1. FonePay");
                    System.out.println(
                            "2. eSewa");
                    System.out.println(
                            "3. Cash");

                    int paymentChoice =
                            sc.nextInt();

                    Payment payment;

                    if (paymentChoice == 1) {
                        payment =
                                new FonePay();
                    } else if (paymentChoice == 2) {
                        payment =
                                new Esewa();
                    } else {
                        payment =
                                new Cash();
                    }

                    payment.pay(amount);
                    break;

                case 5:

                    System.out.println(
                            "Thank you!");
                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid choice.");

            }
        }
    }
}
