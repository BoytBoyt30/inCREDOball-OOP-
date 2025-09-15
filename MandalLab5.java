import java.util.*;

class MandalLab5 {
    public static void main(String[] args) {
        int inSize;
        Scanner scanf = new Scanner(System.in);
        //inputting length using do while exite loop to check min value
        do {
            System.out.print("Enter the size of FizzBuzz program(min. 15): ");
            inSize = scanf.nextInt();
        } while (inSize < 15);
        //fizzbuzz loop
        for (int i = 1; i <= inSize; i++) {
            System.out.print(i + "\t");
            if (i % 3 == 0 || i % 5 == 0) {
                if (i % 3 == 0)
                    System.out.print("Fizz");
                if (i % 5 == 0)
                    System.out.print("Buzz");
            }
            System.out.println();
        }
    }
}