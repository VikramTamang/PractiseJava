package RentalSystem;

public abstract class Vehicle {
    protected  int id ;
    protected  String brand;
    protected  int rentPerDay;
    protected boolean available;

    public Vehicle(int id, String brand, int rentPerDay, boolean available){
        this.id = id;
        this.brand = brand;
        this.available = true;
        this.rentPerDay = rentPerDay;
    }

    public  int getId(){
        return id;
    }

    public String getBrand(){
        return brand;
    }

    public int getRentPerDay(){
        return rentPerDay;
    }

    public boolean isAvailable(){
        return available;
    }

    public void rentVehicle(){
        available = true;
    }

    public void returnVehicle(){
        available = false;
    }

    public abstract void displayDetail();

}




