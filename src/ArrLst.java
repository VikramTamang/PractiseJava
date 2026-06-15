import java.util.ArrayList;
import java.util.Scanner;

public class ArrLst {
    public static void main() {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> foods = new ArrayList<>();

        System.out.println("Enter the number of food u would like : ");
        int numOfFood = sc.nextInt();
        sc.nextLine();

        for(int i= 1; i <= numOfFood; i++){
            System.out.println("Enter food # " +i+ ": ");
            String food = sc.nextLine();
            foods.add(food);

        }
        System.out.println(foods);
        sc.close();

    }
}