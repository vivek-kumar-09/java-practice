public class ch_05_practiceQuestion {
    static void main(String[] args)
    // Question 01:-Write a program to print the following pattern.
    {
//        int row=4;
//        for(int i=row;i>=1;i--){
//            for(int j=1;j<=i;j++){
//                System.out.print("*");
//            }
//            System.out.println("");
//        }

    //Question 02:-Write a program to sum first n even number using while loop.

//    int sum = 0;
//    int n=4;
//    int i=0;
//    while(i<n){
//        //System.out.println();
//        i++;
//    }
//    sum = sum + (2*i);
//        System.out.println("Sum of even number is: ");
//        System.out.println(sum);

        //Question 03:-Write a program to print multiplication table of a given number n.

//        int n=5;
//        System.out.println("table of 5 is :");
//        for(int i=1;i<=10;i++){
//            System.out.printf("%d X %d = %d\n",n,i,n*i);
//        }

        //Question 04:-Write a program to print multiplication table of 10 in reverse order.

//        int n=10;
//        System.out.println("Table of 10 in reverse order:");
//        for(int i=10;i>0;i--){
//            System.out.printf("%d X %d = %d\n",n,i,n*i);
//    }

        //Question 05:- Write a program to find factorial of a given number using for loop.
        // Factorial of n = n * n-1 * n-2 * n-3.....
        // Factorial of 5! = 5*4*3*2*1 = 120

//        int n=5;
//        int i = 1;
//        int factorial = 1;
//        while(i<=n){
//            factorial *=i;
//            i++;
//        }
//        System.out.println(factorial);
    // Question 06:- Write a program to CALCULATE THE SUM OF THE NUMBERS ACCURING IN THE MULTIPLICATION TABLE OF 8.

     int n=8;
     int sum =0;
     for(int i=1;i<=10;i++){
         //System.out.println();
         sum = sum + (n*i);
     }
        System.out.println(sum);
    }
}
