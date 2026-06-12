package RentalSystem;

public class Truck extends Vehicle{
    public Truck(int id, String brand, int rentPerDay, boolean available){
        super(id, brand, rentPerDay, available);
    }
    @Override
    public void displayDetail() {
        System.out.println("The full detail on car : ");
        System.out.println("S.N" +id+ " | Car: " +brand+ " | Rent/Day : " +rentPerDay+ " | Availability : " +available);
    }
}
