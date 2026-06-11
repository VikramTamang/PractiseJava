abstract  class Animal {
    abstract  void walk();
}

class Horse extends Animal {
    public void walk (){
        System.out.println("Walks on 4 legs");
    }
}

class Chicken extends Animal {
    public void walk(){
        System.out.println("Walks on 2 legs");
    }
}

class Dolphines extends Animal {
    public void walk(){
        System.out.println("Dolphines Swim");
    }
}

public class Practise {
    public static void main() {
        Horse hor = new Horse();
        Chicken chi = new Chicken();
        Dolphines dh = new Dolphines();

        hor.walk();
        chi.walk();
        dh.walk();
    }
}