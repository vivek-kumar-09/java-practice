public class ch_03_Practice_Question {
    static void main(String [] args) {
        // Problem 01:- Write a program to convert a string to lolwercase.

        String name = "Vivek Kumar";
        name = name.toLowerCase();
        System.out.println(name);

        // Problem 02:- Write a program to replace spaces with underscore.

        String word = "My name is     vivek   kumar";
        word = word.replace(" ","_");
        System.out.println(word);

        //Problem 03:- Write a program to fill in a letter template which looks like below

        String letter = "Dear </name/>,Thanks a lot";
        letter = letter.replace("</name/>","Vivek");
        System.out.println(letter);

        // Problem 04:- Write a program to detect double and triple spaces in a string.

        String myletter = "This  is my  book";
        System.out.println(myletter.indexOf("  "));
        System.out.println(myletter.indexOf("   "));


    }
    }

