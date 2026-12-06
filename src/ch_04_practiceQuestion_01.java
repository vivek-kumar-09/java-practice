// Write a program to find out whether a student is pass or fail;if it requires total 40% and at
// least 33% in each subject to pass.Assume 3 subject and take marks as an input from the user.
import java.util.Scanner;
public class ch_04_practiceQuestion_01 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float m1,m2,m3;
        System.out.println("Enter your physics marks:");
        m1 = sc.nextFloat();
        System.out.println("Enter your chemistry marks:");
        m2 = sc.nextFloat();
        System.out.println("Enter your Mathematics marks:");
        m3 = sc.nextFloat();
        float avg = (m1+m2+m3)/3.0f;

        if(avg>=40 && m1>33 && m2>33 && m3>33){
            System.out.println("Congratulation,You have been promoted");
        }
        else{
            System.out.println("Sorry, Try again next time");
        }

    }
}
