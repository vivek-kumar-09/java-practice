public class ch_06_break_and_continue {
    static void main() {
//        for(int i=1;i<=5;i++){
//            System.out.println(i);
//            System.out.println("Java is great");
//            if(i==2){
//                System.out.println("Ending the loop");
//                break;
//            }
//        }
        // for continue.


//        for(int i=1;i<=5;i++){
//            if(i==2){
//                System.out.println("Ending of loop");
//                continue;
//            }
//            System.out.println(i);
//            System.out.println("Java is great");
//        }
        int i = 0;
        do{
            i++;
            if(i==2){
                System.out.println("Endind the loop");
                continue;
            }
            System.out.println(i);
            System.out.println("Java is great");
        }while(i<=10);
        System.out.println("loop ends here");
    }
}

