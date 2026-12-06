public class Chapter_03_String {
    public static void main (String[]  args){
        String name = "Vivek";
        int value = name.length();
        System.out.println(value);

        String lstring = name.toLowerCase();
        System.out.println(lstring);

        String ustring = name.toUpperCase();
        System.out.println(ustring);

        String nonTrimmedstring = "        Vivek        ";
        System.out.println(nonTrimmedstring);

        String Trimmedstring;
        System.out.println(nonTrimmedstring.trim());

        System.out.println(name.substring(1));
        System.out.println(name.substring(1,4));

        System.out.println(name.replace('V','B'));
        System.out.println(name.replace("vek","ty"));

        System.out.println(name.startsWith("Vi"));
        System.out.println(name.endsWith("ek"));

        System.out.println(name.charAt(3));
        System.out.println(name.indexOf("k"));

        String modifiedName = "vivvevvekkk";
        System.out.println(modifiedName.indexOf("vve",1
        ));
    }
}
