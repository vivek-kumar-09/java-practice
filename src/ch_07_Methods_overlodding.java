public class ch_07_Methods_overlodding {
    static void change(int a ) {
        a = 100;
    }
        static void change2(int [] arr ){
        arr[0] = 98;
    }
    static void foo(){
        System.out.println("Good morning bro!");
    }
    static void foo(int a){
        System.out.println("Good morning" + a + " bro!");
    }
    static void foo(int a,int b){
        System.out.println("Good morning " + a + " bro! ");
        System.out.println("Good morning " + b + " bro! ");
    }
    static void telljock(){
        System.out.println("I invented a new word!\n" + "Plagiarism");
    }
    public static void main(String [] args) {
        // case:-1 changing the integer.
//        int [] marks = { 95,85,75,68,98};
//        int x = 45;
//        change(x);
//        System.out.println("The value of x after running change is : " + x);
      //  telljock();

        // case:-2 changing the array.
        int [] marks = { 95,85,75,68,98};
        change2(marks);
        System.out.println("The value of x after running change is : " + marks[0]);
        //foo();
        //foo(2000,3000);
    }
}
