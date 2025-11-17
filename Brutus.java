public class Brutus {
//comment to be added 3,19,31,49,64,77 as per codegrade)

    /**
    * to count the occurances of each character
    * @param input -->The ciphered string
    * @return letterCounts-->An array containing the number of times each character appears in the string.
    */
    public static int[] count(String input) {
        int[] letterCounts = new int[26];
        input = input.toLowerCase();
        int stringLength = input.length(); 
        char current;
        for (int i = 0; i < stringLength; i++) {
            current = input.charAt(i);
            boolean check = Character.isLetter(current);
            if (check) {
                letterCounts[current - 'a']++;
            }
        }
        return letterCounts;
    }

    /**
    * to count the frequency of each character occuring in the input string 
    * @param input -->The ciphered string
    * @return letterFrequency  --> An arrya with characters as keys and their frequencies as values.
    */
    public static double[] frequency(String input) {
        int[] letterCounts = count(input);
        int stringLength = input.length();
        double[] letterFrequency = new double[26]; 
        double charFrequency;
        for (int i = 0; i < 26; i++) {
            charFrequency = (double)letterCounts[i]/stringLength;
            letterFrequency[i] = charFrequency;
        }
        return letterFrequency;
}
     /**
    * to count the chiSquared value of each string
    * @param calculatedValue  -->The frequency of each character in a given string.
    * @param givenValue --> The frequency of each character in actual English.
    * @return chisqValue --> Chi-squared value between the given string  and the key
    */
    public static double chiSquared(double[] calculatedValue, double[] givenValue) {
        double chiSquaredValue = 0.0;
        double numeratorRoot;
        double numerator;
        for (int i = 0; i < 26; i++) {
            numeratorRoot=(calculatedValue[i]-givenValue[i]);
            numerator=Math.pow(numeratorRoot,2);
         chiSquaredValue += numerator/givenValue[i];
        }
        return chiSquaredValue;
}

    public static final double[] english = {
        0.0855, 0.0160, 0.0316, 0.0387, 0.1210, 0.0218, 0.0209, 0.0496, 0.0733,
        0.0022, 0.0081, 0.0421, 0.0253, 0.0717, 0.0747, 0.0207, 0.0010, 0.0633,
        0.0673, 0.0894, 0.0268, 0.0106, 0.0183, 0.0019, 0.0172, 0.0011
    };

    /**
    * to rotate a character by a given number of spaces
    * @param shift -->The number to rotate the spaces by
    * @param c -->The character to be rotated
    * @return -->the rotated character 
    */
    public static char rotate(int shift, char c)
    {   char base;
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
    {   int len = usedstring.length();
        String newstring = "";
        char charappend;
        for (int i = 0; i < len; i++){
            charappend= rotate(shift, usedstring.charAt(i));
            newstring= newstring+ charappend;
        }
        return newstring;

    }

    /**
    * to implement the mehtods created above
    * @param args --->The terminal arguments passed in
    * @param string --> The string to be de-ciphered 
    * @return -->the de-ciphered string
    */
    public static void main(String[] args) {
        if (args.length<1) {
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Brutus \"cipher text\"");
            return;
        }
        else if(args.length>1){
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Brutus \"cipher text\"");
            return;
        }


        String cipherinput=args[0];
        double[] chicalculatedvalue= new double[26];
        
        for(int i=0;i<=25;i++){
            String checkValue=rotate(i,cipherinput);
            double[] calcValue = frequency(checkValue);
            double newValue=chiSquared(calcValue,english);
            chicalculatedvalue[i]=newValue;
        }

        double minValue = chicalculatedvalue[0]; 
        int checkmin=0;
        for (int i = 0; i < 26; i++) {
        if (chicalculatedvalue[i] < minValue) {
            minValue = chicalculatedvalue[i];
            checkmin=i;
        }
        }

        int keyshift=checkmin;
        String decipheredText=rotate(keyshift, cipherinput);
        System.out.print(decipheredText);
}
}

