class Toyoto{
    String name;
    String model;
    String color;

    public void details(){
        System.out.println("The full detail of the car : ");
    }
}

class Supra extends  Toyoto{

    public void carSupra (){
        System.out.println("It' " + name+ ",90's" +model + ". Every one's fav in " +color);
    }
}

class Celcia extends Toyoto{
    public void carCelcia (){
        System.out.println("It' " + name+ ",90's" +model + ". Every one's fav in " +color);
    }
}

public class Main {
    public static void main(String[] args) {
        Toyoto ty = new Toyoto();
        ty.details();

        Supra sup = new Supra();
        sup.name = "Supra ";
        sup.model = "A80";
        sup.color = "Black";
        sup.carSupra();

        Celcia cel = new Celcia();
        cel.name = "Celcia";
        cel.model = "GT";
        cel.color = "Navy blue";
        cel.carCelcia();
    }
}
