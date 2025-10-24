import java.util.Scanner;
public class Week4HWQ2_Chang {

	public static void main(String[] args) {
		
		 // Named constants
        final int BASE_COST = 65;
        final int UNIT_CHARGE = 5;
        final int EXTREME_THRESHOLD = 90;
        final double SURCHARGE = 220;

        Scanner input = new Scanner(System.in);

        // Prompt user for regulatory and observed speeds
        System.out.print("Enter the regulatory speed: ");
        int regulatorySpeed = input.nextInt();

        System.out.print("Enter the actual observed speed: ");
        int actualSpeed = input.nextInt();

        System.out.println(); // blank line before results

        // Decision logic
        if (actualSpeed <= regulatorySpeed) {
            System.out.println("    Speed is within legal range.");
        } else {
            int excess = actualSpeed - regulatorySpeed;
            int additionalCharge = excess * UNIT_CHARGE;

            System.out.println("    Speed exceeds the limit.");
            System.out.printf("    Base fine: $%.2f%n", (double) BASE_COST);
            System.out.printf("    Additional charge for %d mph over: $%.2f%n", 
                              excess, (double) additionalCharge);

            double totalFine = BASE_COST + additionalCharge;

            if (actualSpeed >= EXTREME_THRESHOLD) {
                System.out.printf("    Extreme speed surcharge applied: $%.2f%n", SURCHARGE);
                totalFine += SURCHARGE;
            }

            System.out.printf("    Total fine: $%.2f%n", totalFine);
        }

        input.close();
	}

}
