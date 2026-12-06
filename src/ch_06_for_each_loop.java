public class ch_06_for_each_loop {
    static void main() {
       // int [] marks ={98,45,79,99,80};
      /*  float [] marks = {98.5f,45.5f,79.5f,99.5f,80.5f};
        String [] Students = {"Vivek" , "Sagar" , "Karan" , "Rohan"};
        System.out.println(marks.length);
        System.out.println(marks[3]);
        System.out.println(Students.length);
        System.out.println(Students[2]);
        */
       int [] marks = {98,45,79,99,80};
        //System.out.println(marks.length);

        // Displaying the array (Naive way).

     /*   System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);
      */

        // Displaying the array (For loop).
        System.out.println("Printing using for loop");
        for(int i=0;i<marks.length;i++){
            System.out.println(marks[i]);
        }

        // Displaying the array using  (For each loop).
        System.out.println("Printing using for each loop");
        for (int mark : marks) {
            System.out.println(mark);
        }
    }
}
