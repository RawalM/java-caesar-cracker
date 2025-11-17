
public class Caesar {
    /**
    * to rotate a character by a given number of spaces
    * @param shift -->The number to rotate the spaces by
    * @param c -->The character to be rotated
    * @return -->the rotated character 
    */

    public static char rotate(int shift, char c)
    {
        char base;
        if (!Character.isLetter(c)) {
            return c; 
        }
        if (Character.isUpperCase(c)){
            base='A';
        }
        else{
            base='a';
        }
        char newchar= (char)(base + (c - base + shift + 26) % 26);
        return newchar;

    }

    /**
    * to rotate a string by a given number of spaces
    * @param shift -->The number to rotate the spaces by
    * @param usedstring -->The string to be rotated
    * @return -->the rotated string 
    */

    public static String rotate(int shift, String usedstring)
   
    {
        int len = usedstring.length();
        String newstring = "";
        char charappend;
        for (int i = 0; i < len; i++){
            charappend= rotate(shift, usedstring.charAt(i));
            newstring= newstring+ charappend;
        }
        return newstring;

}

/**
* to implement the rotate methods created above
* @param args -->The terminal  arguments passed in
* @param string -->The string to be ciphered 
* @return -->the rotated character/string 
*/
public static void main(String[] args)

 {
    if (args.length > 2) {
        System.out.println("Too many parameters!");
        System.out.println("Usage: java Caesar n \"cipher text\"");
        return;
    } else if (args.length < 2) {
        System.out.println("Too few parameters!");
        System.out.println("Usage: java Caesar n \"cipher text\"");
        return;
    }

    int shift = Integer.parseInt(args[0]);
    String usedstring = args[1];
    char c;
    char newchar;
    String newstring;

    if (usedstring.length() == 1) {
        c = usedstring.charAt(0);
        newchar = rotate(shift, c);
        System.out.println(newchar);
    } else {
        newstring = rotate(shift, usedstring);
        System.out.println(newstring);
    }
}
}