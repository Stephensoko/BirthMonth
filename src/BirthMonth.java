import java.util.Scanner;

public class BirthMonth {
    public static void main(String[] args) {

        // Ask for birth month
        // If between 1 and 12 print it
        // Else print error

        Scanner in = new Scanner(System.in);

        System.out.print("Enter your birth month: ");
        int month = in.nextInt();

        if (month >= 1 && month <= 12) {
            System.out.println("Your birth month is: " + month);
        } else {
            System.out.println("You entered an incorrect month value: " + month);
        }
    }
}
