package Voting_System;
import java.util.ArrayList;
import java.util.Scanner;

public class VotingSystem {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        ArrayList<Integer> count = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        //adding the name and count of the candidates
        name.add("Hari");
        count.add(1);

        name.add("Sham");
        count.add(2);

        //displaying the element
        System.out.println("-----The Candiate we have are ");
        for(int i=0; i<name.size(); i++ ){
            System.out.println("SN : " +count.get(i)+ " | Name : " +name.get(i) );
        }

        System.out.println("Total number of candidate we have : " +count.size());
        System.out.println("Total number of indexes we have : " +count);

        //Asking for user name for removal
        System.out.println("---Enter the candidate name u want to remove :  ");
        String input = sc.nextLine();

        if(name.contains(input)){
            name.remove(input);
            System.out.println("The candidate has been removed "  );
        }else{
            System.out.println("Cannot be removed. ");
        }

        //update after removing
        System.out.println("Total updated number of indexes we have : " +name.size());
        System.out.println("Total updated number of Candidate we have : " +name);

        //Asking for user name for add
        System.out.println("---Enter the candidate name u want to add :  ");
        String inName = sc.nextLine();

        if(!name.contains(inName)){
            name.add(inName);
            System.out.println("The candidate has been added "  );
        }else{
            System.out.println("Cannot be added. ");
        }
        //Deleting
//        System.out.println("---Deleting the candidate  ");
//        name.remove(1);
//        for(int i=0; i<name.size(); i++ ){
//            System.out.println("SN : " +count.get(i+1)+ " | Name : " +name.get(i) );
//        }

        //after adding
        System.out.println("Total updated number of indexes we have : " +name.size());
        System.out.println("Total updated number of Candidate we have : " +name);
    }
}
