import java.util.Scanner;

// Write a program which asks the user to enter his/her name and
// greets them with "Hello <name>,have a good day" text.
public class Question04 {
    public static void main( String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name:");
        String name = sc.next();
        System.out.println("Hello "  +  name  +  " have a good day!");
       // System.out.println(name);

    }
}
