import java.util.*;

class MandalLab6 {
    public static void main(String[] args) {
        int inSize = 0;
        long result;
        Scanner scanf = new Scanner (System.in);

        while (inSize >= 0) {
            System.out.print("Enter integer to get factorial(Less than 0 to exit): ");
            inSize = scanf.nextInt();
            if (inSize >= 0) {
                result = getFactorial(inSize);
                System.out.println("Factorial of " + inSize + "! is: " + result);
            } else return;
        }
    }
    public static long getFactorial(int num) {
        if (num == 0 || num == 1) return 1;
        else return num * getFactorial(num-1);
    }
}