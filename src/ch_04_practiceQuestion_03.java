// Write a program to find out the day of the week given the numbers
// ( 1 for monday,2 for tuesday ....and so on !)
import java.util.Scanner;
public class ch_04_practiceQuestion_03 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num;
        num = sc.nextInt();

        switch(num){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
                case 3:
                System.out.println("Wednesday");
                break;
                case 4:
                System.out.println("Thursday");
                break;
                case 5:
                System.out.println("Friday");
                break;
                case 6:
                System.out.println("Saturday");
                break;
                case 7:
                System.out.println("Sunday");
                break;
            default:

        }
    }
}
