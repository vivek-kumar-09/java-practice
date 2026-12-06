public class ch_06_array {
    static void main() {
        //There are three main ways to create an array in java.

        // 1. - Declaration and memory allocation.
        // int [] marks = new int[5];

        // 2. - Declaration and then memory allocation.
      /*  int [] marks;
        marks = new int[5];
        //initialization.
        marks[0]=100;
        marks[1]=70;
        marks[2]=80;
        marks[3]=60;
        marks[4]=90;
      */
        // 3. - Declaration, memory allocation and initialization.
        int[]marks = {100,70,80,60,90};
        System.out.println(marks[3]);
    }
}
