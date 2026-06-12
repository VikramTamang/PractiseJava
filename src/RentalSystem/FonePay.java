package RentalSystem;

public class FonePay implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("The Amount in Rs " +amount);
        System.out.println("The payment has been done. ");
    }
}
