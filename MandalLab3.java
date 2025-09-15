import java.util.*;

class MandalLab3 {
    public static void main(String[] args) {
        int InputSize;
        Scanner scanf = new Scanner(System.in);
        //Scan input size
        do {
            System.out.print("Input size for Fibonacci sequence: ");
            InputSize = scanf.nextInt();
        } while (InputSize <= 0);
        //looping
        int n1 = 1, n2 = 0, nth, temp;
        System.out.print(n1);
        for (int i = 1; i < InputSize; i++) {
            nth = n1 + n2;
            temp = n1;
            n1 = nth;
            n2 = temp;
            System.out.print(" " + nth);
        }
    }
}