public class ch_04_logical {
        static void main(String []  args) {
            boolean a = true;
            boolean b = false;
            System.out.println("For AND operator.......");
            if(a && b){
                System.out.println("Y");
            }
            else{
                System.out.println("N");
            }

            System.out.println("For OR operator");
            if(a||b){
                System.out.println("Y");
            }
            else{
                System.out.println("N");
            }

            System.out.println(" For NOT operator");
            System.out.println("Not(a) is ");
            System.out.println(!a);
            System.out.println(!b);
        }
    }
