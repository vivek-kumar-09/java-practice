// Write a program to calculate percentage of a given student in CBSE board exam.
// His marks from 5 subjects must be taken as input from the keyboard
// Question 01
import java.util.Scanner;
public class Question01 {
    public static void main(String  [] args){
        System.out.println("Taking input from user");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of English:");
        float a = sc.nextInt();
        System.out.println("Enter the number of Hindi:");
        float b = sc.nextInt();
        System.out.println("Enter the number of Maths:");
        float c = sc.nextInt();
        System.out.println("Enter the number of SSt:");
        float d = sc.nextInt();
        System.out.println("Enter the number of Science:");
        float e = sc.nextInt();
        float total = (a+b+c+d+e)/500;
        float percentage = total*100;
        System.out.println("percentage of these number is:");
        System.out.println(percentage);
    }
}
