package RentalSystem;
import java.util.ArrayList;

public class RentalService {

    private ArrayList<Vehicle> vehicles =
            new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void displayVehicles() {

        for (Vehicle vehicle : vehicles) {
            vehicle.displayDetail();
        }
    }

    public Vehicle findVehicle(int id) {

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getId() == id) {
                return vehicle;
            }
        }

        return null;
    }

    public void rentVehicle(int id) {

        Vehicle vehicle = findVehicle(id);

        if (vehicle != null && vehicle.isAvailable()) {

            vehicle.rentVehicle();

            System.out.println(
                    "Vehicle rented successfully."
            );

        } else {

            System.out.println(
                    "Vehicle unavailable."
            );
        }
    }

    public void returnVehicle(int id) {

        Vehicle vehicle = findVehicle(id);

        if (vehicle != null) {

            vehicle.returnVehicle();

            System.out.println(
                    "Vehicle returned."
            );
        }
    }
}
