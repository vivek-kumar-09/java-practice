// Calculate income tax paid by an employee to the government as per the slabs mentioned below.
import java.util.Scanner;
public class ch_04_practiceQuestion_02 {
    static void main() {
        System.out.println("Enter your income:");
        Scanner sc = new Scanner(System.in);
        float tax = 0;
      //  float income;
        float income = sc.nextFloat();
         if (income<=400000){
             tax = tax + 0;
         }
         else if(income>400000 && income<=800000){
             tax = tax +0.05f*(income - 400000);
        }
         else if ( income>800000 && income<=1200000){
             tax = tax + 0.05f*(800000-400000);
             tax = tax + 0.10f*(income-800000);
         }
         else if(income>1200000 && income<=1600000){
             tax = tax + 0.05f*(800000-400000);
             tax = tax + 0.10f*(1200000-800000);
             tax = tax + 0.15f*(income-1200000);
         }
         else if(income>1600000 && income<=2000000){
             tax = tax + 0.05f*(800000-400000);
             tax = tax + 0.10f*(1200000-800000);
             tax = tax + 0.15f*(1600000-1200000);
             tax = tax + 0.20f*(income-1600000);
         }
         else if(income>2000000 && income<=2400000){
             tax = tax + 0.05f*(800000-400000);
             tax = tax + 0.10f*(1200000-800000);
             tax = tax + 0.15f*(1600000-1200000);
             tax = tax + 0.20f*(2000000-1600000);
             tax = tax + 0.25f*(income-2000000);
         }
         else if(income>2400000){
             tax = tax + 0.05f*(800000-400000);
             tax = tax + 0.10f*(1200000-800000);
             tax = tax + 0.15f*(1600000-1200000);
             tax = tax + 0.20f*(2000000-1600000);
             tax = tax + 0.25f*(2400000-2000000);
             tax = tax + 0.30f*(income-2400000);
         }
        System.out.println("The total tax paid by the employee is:"  +tax);
    }
}
