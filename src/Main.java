import java.util.Scanner;

public class Main {

    private static final double LBS_TO_KGS = 0.453592;
    private static final double KGS_TO_LBS = 2.20462;

    public static void main(String[] args){
        System.out.println("=== Weight Conversion Program ===");

        Scanner scanner = new Scanner(System.in);

        int choice;
        double weight;
        double convertedWeight;

        System.out.println("1 - Convert lbs to kgs");
        System.out.println("2 - Convert kgs to lbs");
        System.out.print("Choose an option: ");

        choice = scanner.nextInt();

        if (choice == 1) {

            System.out.print("Enter the weight in lbs: ");
            weight = scanner.nextDouble();

            convertedWeight = weight * LBS_TO_KGS;

            System.out.printf("Converted weight: %.2f kgs%n", convertedWeight);

        } else if (choice == 2) {

            System.out.print("Enter the weight in kgs: ");
            weight = scanner.nextDouble();

            convertedWeight = weight * KGS_TO_LBS;

            System.out.printf("Converted weight: %.2f lbs%n", convertedWeight);

        } else {
            System.out.println("Invalid option selected.");
        }

        scanner.close();
    }
}
