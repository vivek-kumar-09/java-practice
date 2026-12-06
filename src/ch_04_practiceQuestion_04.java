//Write a program to find whether a year entered by the user is a leap year or not.

import java.util.Scanner;
public class ch_04_practiceQuestion_04 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year:");
        int year;
        year = sc.nextInt();
        if(year%4==0 && year%100!=0 || year%400==00 ){
            System.out.println("Given year is a leap year");
        }
        else{
            System.out.println("Given year is not a leap year");
        }
    }
}
