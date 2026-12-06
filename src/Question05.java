import java.util.Scanner;
// Write a program to convert li;ometer to miles.
public class Question05 {
    public static void main( String []  args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the kilometer:");
        double kilometer = sc.nextFloat();
        double miles = kilometer/1.6;
        System.out.println(miles);

    }
}
