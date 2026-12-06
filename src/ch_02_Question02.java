// Write a program to encrypt a grade by adding 8 to it. Decrypt it to show the correct grade.
import java.util.Scanner;
public class ch_02_Question02 {
    public static void main(String[] args){
        char grade = 'B';
        grade = (char)(grade + 8);
        System.out.println(grade);
        //Decrypting the grade
        grade = (char)(grade-8);
        System.out.println(grade);
    }

}
