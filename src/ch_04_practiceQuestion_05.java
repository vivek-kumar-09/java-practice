// Write a program to find out the type of website from the url.
import java.util.Scanner;
public class ch_04_practiceQuestion_05 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String website ;
        System.out.println("Enter the website name:");
        website = sc.next();
        if(website.endsWith(".com")){
            System.out.println("This is a commercial website");
        }
        else if(website.endsWith(".org")){
            System.out.println("This is a organization website");
        }
        else if(website.endsWith(".in")){
            System.out.println("This is a Indian website");
        }
    }
}
