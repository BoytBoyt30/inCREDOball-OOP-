import java.util.*;

class MandalLab2 {
    public static void main(String[] args) {
        int inputYears;
        float inputAmount = 0, compoundedAmount, interest = 0;
        Scanner scanf = new Scanner(System.in);

        do {
            System.out.print("Enter Amount: ");
            inputAmount = scanf.nextInt();
        } while (inputAmount < 0);

        do {
            System.out.print("Enter Years: ");
            inputYears = scanf.nextInt();
        } while (inputYears < 0);

        compoundedAmount = inputAmount;
        for (int i = 0; i < inputYears; i++) {
            compoundedAmount *= 1.10;
        }

        String formattedString = String.format("Total amount after interest: %.2f", compoundedAmount);
        System.out.println(formattedString);
    }
}
