import java.util.Scanner;
public class ch_04_conditionals {
    static void main(String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the age:");
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("You are eligible for driving");
        }
        else{
            System.out.println("You are not eligible");
        }
    }
}
