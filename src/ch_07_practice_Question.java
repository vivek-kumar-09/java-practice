// Question 01:- Write a method to print multiplication table of a number n.
import java.util.Scanner;
public class ch_07_practice_Question {
    static void multiplication(int n){
        for (int i = 1; i <= 10; i++){
            System.out.printf("%d X %d = %d\n",n,i,n*i);
        }
        }
// Question 02:- Write a program to print the following pattern.       

        static void pattern1(int n){
            for (int i = 1; i <= n; i++){
                for(int j = 1; j <= i; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
    
    
// Question 03:= Write a recursive function to calculate sum of first n natural number.

static int sumrec(
        int n){
    if (n==1){
        return 1;
    }
    return n + sumrec(n-1);
}


// Question 04:-Write a program to print the following pattern.

static void pattern2(int n){
    for (int i = n; i >=1 ; i--){
        for (int j = 1; j <= i; j++){
            System.out.print("*");
        }
        System.out.println();
    }
}
    // Question 05 :- Write a function to print nth term of Fibonacci series using recursion.

    static int fib(int n){
    if (n==1){
        return 0;
    }
    else if (n==2){
        return 1;
    }
    else{
        return fib(n-1)+fib(n-2);
    }
    }

    // Question 06- Write question no. 2 with recursion.

    static int pattern1_rec(int n){
         if(n>0){
            pattern1_rec(n-1);
                for(int i = 1;i<n;i++){
            System.out.print("*");
        }
        System.out.println();
    };
        return n;
    }

    //Question 07:- Write a function to convert Celsius into Fahrenheit.

    static float Fahrenheit(float n){
   // Fahrenheit = (celcius * 9/5) + 32;
    return (n*9/5) + 32;
    }

    public static void main(String []  args) {
        System.out.println("Enter thr value of n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       // multiplication(n);
        
        // Question 02.
       // ch_07_practice_Question.pattern1(n);
        
        // Question 03.
//        int c = sumrec(n);
//        System.out.println(c);

        // Question 04:-
       // pattern2(n);


        // Question 05.
        //Fibonacci series = 0,1,1,2,3,5,8,13,21,34
//        int result = fib(n);
//        System.out.println(result);

        // Question 06.
        // pattern1_rec(3)
        // pattern1_rec(2) + 3 times star and new line
        // pattern1_rec(1) + 2 times star and new line + 3 times star and new line
        // pattern1_rec(0) + 1 times star and new line + 2 times star and new line + 3 times star and new line

//        int pattern1_rec =  n;
//        System.out.print(pattern1_rec(n));

        // Question 07.
        float result = Fahrenheit(n);
        System.out.println("The result is: " + result);
    }

