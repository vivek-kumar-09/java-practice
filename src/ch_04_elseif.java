import java.util.Scanner;
public class ch_04_elseif {
    static void main(String [] args) {
            int age;
        System.out.println("Enter your age:");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        if (age>=18 && age<=30){
            System.out.println("You are eligible to get driving licence");
        }
        else if(age>=30 && age<=45){
            System.out.println("You are semi-experienced");
        }
        else if(age>=45){
            System.out.println("You are experienced");
        }
        else{
            System.out.println("You are not eligible");
        }
    }
}
