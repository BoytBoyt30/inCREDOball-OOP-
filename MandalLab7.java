import java.util.*;

class MandalLab7 {
    public static void main(String[] args) {
        int inputNum;
        Scanner scanf = new Scanner(System.in);
        while (true) {
            System.out.print("Enter an integer: ");
            inputNum = scanf.nextInt();
            if (inputNum > 11) { //display only if num > 11
                long result = getReverse(inputNum);
                System.out.println("Reverse result: " + result);
            }
            if (inputNum < 0) return;
        }
    }
    public static long getReverse(int num) {
        long resultRev = 0;
        int temp;
        while (num != 0) { //terminate loop when original num reaches 0
            temp = num % 10;
            resultRev = (resultRev * 10) + temp;
            num = num / 10;
        }
        return resultRev;
    }
}