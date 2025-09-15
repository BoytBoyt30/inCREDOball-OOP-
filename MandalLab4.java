import java.util.*;

class MandalLab4 {
    public static void main(String[] args) {
        String inText;
        int strLen;
        do {
            Scanner scanf = new Scanner(System.in);
            System.out.print("Enter any string: ");
            //initialze&declare
            inText = scanf.nextLine();
            strLen =  inText.length();
            char c;
            //reversing loop
            System.out.print("The reverse of " +  inText + " is: ");
            for (int i = 0; i < strLen; i++) {
                c = inText.charAt(strLen - i - 1);
                System.out.print(c);
            }
            System.out.println();
        } while (!inText.equalsIgnoreCase("tiuq"));
    }
}