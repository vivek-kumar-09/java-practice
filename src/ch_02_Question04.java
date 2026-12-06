import java.util.Scanner;
public class ch_02_Question04 {
    public static void main(String [] args){
        System.out.println("Taking inout from user");
         Scanner Sc = new Scanner(System.in);
        System.out.println(" Enter the value of a:");
        float a = Sc.nextFloat();
        System.out.println("Enter the value of s:");
        float s = Sc.nextFloat();
        System.out.println("Enter the value of v:");
        float v = Sc.nextFloat();
        System.out.println("Enter the value of u:");
        float u = Sc.nextFloat();
        float x = (v*v-u*u);
        float y = (2*a*s);
        float z = x/y;
        System.out.println(z);

    }
}
