import java.util.*;

class MandalLab1 {
    public static void main(String[] args) {
        int inputSize;
        Scanner scanf = new Scanner(System.in);

        do {
            System.out.print("How many integers to input (min 5): ");
            inputSize = scanf.nextInt();
        } while (inputSize < 5);

        //Declaring & Initializing
        int num, total = 0, max = 0, min = 0, sumPos = 0, sumNeg = 0, countNeg = 0, countBetween = 0;

        for (int i = 1; i <= inputSize; i++) {
            System.out.print("Enter " + i + ": ");
            num = scanf.nextInt();

            total += num;

            if (i == 1) {
                max = num;
                min = num;
            }
            if (num > max)
                max = num;
            if (num < min)
                min = num;

            if (num > 0) {
                sumPos += num;
            }
            if (num < 0) {
                sumNeg += num;
            }
            if (num < 0)
                countNeg++;
            if (num > 50 && num < 100)
                countBetween++;
        }

        //Display output
        System.out.println("Total: " +  total);
        System.out.println("Largest: " + max);
        System.out.println("Smallest: " + min);
        System.out.println("Sum of all positive integers: " + sumPos);
        System.out.println("Sum of all negative integers: "  + sumNeg);
        System.out.println("Negative numbers entered: " + countNeg);
        System.out.println("Numbers between 50 and 100: " +  countBetween);
    }
}