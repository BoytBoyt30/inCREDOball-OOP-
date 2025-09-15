import java.util.*;

class MandalLab8 {
    public static void main(String[] args) {
        int inputNum;
        char retry;
        Scanner scanf = new Scanner (System.in);

        do {
            System.out.print("Enter decimal to convert: ");
            inputNum = scanf.nextInt();

            long result = toBinary(inputNum);
            System.out.println(inputNum + " in decimal is = to " + result + " in binary.");
            System.out.print("Would you like to try again?(y\\n) ");
            retry = scanf.next().charAt(0);
        } while (retry == 'y');
    }
    public static long toBinary(int num) {
        long resultBin = 0;
        int resultPlace = 1;
        int remainder;
            while (num != 0) {
                remainder = num % 2;
                resultBin = (remainder * resultPlace) + resultBin;
                resultPlace *= 10;
                num = num / 2;
            }
        return resultBin;
    }
}