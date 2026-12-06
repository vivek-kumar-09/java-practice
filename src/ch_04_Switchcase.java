import java.util.Scanner;
public class ch_04_Switchcase {
    static void main(String []  args) {
        System.out.println("Enter your age:");
        int age;
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();

        switch(age){
            case 18:
            System.out.println("You are adult");
            break;
            case 24:
                System.out.println("You are getting a job");
                break;
            case 60:
                System.out.println("You are getting retire");
                break;
            default:
                System.out.println("Enjoy your life");
        }

    }
}
