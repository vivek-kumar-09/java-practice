// Question 01:- Create an array of 5 floats and calculate their sum.

public class ch_06_practiceQuestion {
   // private static float element;

    static void main(String [] args) {
//        float [] marks = {90.5f,85.5f,65.5f,48.5f,25.5f};
//        float sum = 0.0f;
//        for(int i=0;i<marks.length;i++){
//            sum +=marks[i];;
//        }
//        System.out.println("Sum: " + sum);

        // Question 02 :- Write a program to find out whether a given integer is present in an array or not.

//        float [] marks = {90.5f,85.5f,65.5f,48.5f,25.5f};
//        float num = 85.0f;
//        boolean isanarray = false;
//        for(float element : marks){
//            if(num == element){
//                isanarray = true;
//                break;
//            }
//        }
//        if(isanarray){
//            System.out.println("The value is present in the array");
//        }
//        else{
//            System.out.println("The value is not present in the array");


        //Question 03:- Calculate the average marks from an array containing marks of all students in physics using for each loop.

//        float [] marks = {90.5f,75.5f,98.5f,69.5f,74.5f};
//        float sum = 0.0f;
//        float avg = 0.0f;
//        for( float element:marks){
//            sum = sum + element;
//            avg = sum/marks.length;
//        }
//        System.out.println("The average of an array is: " + avg);

        // Question 04:- Create a program tp add two matrices of size 2 X 3.

//        int row = 2;
//        int colm = 3;
//        int [][] mat1 ={  {14,12,13},
//                          {25,23,25}
//    };
//        int [][] mat2 = {  {24,25,28},
//                           {17,18,19}
//                };
//        //Adding corresponding element of the matrices
//        int [][] sum =  new int [row][colm];
//        for(int i=0;i<row;i++){
//            for(int j=0;j<colm;j++){
//                sum [i][j] = mat1[i][j] + mat2[i][j];
//            }
//        }
//        System.out.println("Resultant matrices (sum): ");
//        for(int i=0;i<row;i++){
//            for(int j=0;j<colm;j++){
//                System.out.print(sum[i][j] + "\t");
//            }
//            System.out.println();
//    }

        //Question 05:- Write a program to reverse an array
//        int [] arr = {74,58,45,63,85,45};
//        int i = 0;
//        int j = arr.length-1;
//        int temp;
//        while(i<j){
//            temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//            i++;
//            j--;
//        }
//        for(int element:arr){
//            System.out.print(element + " ");
//        }

        // Question 06:- Write a program to find the maximum element in an array.

//        int [] marks = {156,45,854,5645,152,545,52,552,45,15,1,5,};
//        int max = 0;
//        for(int element:marks){
//            if(element>max){
//                max = element;
//            }
//        }
//        System.out.println("The maximum number in this array is:" + max);

        // Question 07:- Write a program to find the maximum element in this array.

        int [] arr = {156,45,854,5645,152,545,52,552,45,15, -1,0,3};
        int min = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }
       System.out.println("The minimum number in this array is:" + min);

    }
}
