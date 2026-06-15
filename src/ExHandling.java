import java.util.InputMismatchException;
import java.util.Scanner;
public class ExHandling {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         try{
             System.out.println("Enter a number : ");
             int num = sc.nextInt();
             System.out.println(num);
         }
         catch(InputMismatchException e ){
             System.out.println("That' wasn't  a number ! ");
         }
         catch(ArithmeticException e ){
             System.out.println("Arithmetic Error  ");
         }
         catch (Exception e){
             System.out.println("Something went run !");
         }
         finally {
             sc.close();
             System.out.println("This always runs ");
         }
    }
}
