// Use comparison operator to find out whether a given number is greater than the user entered number or not.
import java.util.Scanner;
public class ch_02_Question03 {
    public static void main(String[] args){
        System.out.println("Taking input from user");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int b = sc.nextInt();
        boolean num  = b > 10;
        System.out.println(num);


    }
}


