import java.util.Scanner;
public class ch_07_Recursion {
    // Factorial (0) = 1
    // Factorial(n) = n * n-1 * ....1
    // Factorial(5) = 5 * 4 * 3 * 2 * 1
    // Factorial(n) = n * factorial (n-1)

    static int factorial(int n){
        if (n == 0 || n == 1){
            return 1;
        }
        else {
            return n * factorial(n - 1);
        }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n:");
        int n = sc.nextInt();
        System.out.println("The factorial of given number is: " + factorial(n));

    }
 }
