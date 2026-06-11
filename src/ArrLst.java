import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ArrLst {
    public static void main() {
        ArrayList<Integer> num= new ArrayList<Integer>();
        ArrayList<String> name = new ArrayList<String>();

        num.add(5);
        num.add(1);
        num.add(3);

        System.out.println(" The number of element we have is :  " +num);

        //get elements
        int element = num.get(0);
        System.out.println("The number at zero index is : " + element);

        //add el in between
        num.add(1, 4);
        System.out.println("After adding a element at the one index is : "+num);

        //set elemet
        num.set(0, 7);
        System.out.println("Change the element in the zero index :" +num);

        //removing
        num.remove(2);
        System.out.println("Deleting the element i the 2 index : " +num);

        //size
        int size = num.size();
        System.out.println("The size of the element is : " +size);

        //loop
        for(int i =0; i<num.size(); i++){
            System.out.println("The size of the elemts are : " +num.get(i));
        }

        //sorting
        Collections.sort(num);
        System.out.println("the collection of the elements are : " +num);

    }
}
