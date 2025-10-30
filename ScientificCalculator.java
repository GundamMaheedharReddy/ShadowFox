import java.util.Scanner;

public class ScientificCalculator {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n====== Console-Based Calculator ======");
            System.out.println("1. Basic Arithmetic");
            System.out.println("2. Scientific Calculations");
            System.out.println("3. Unit Conversions");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: basicArithmetic(); break;
                case 2: scientificCalc(); break;
                case 3: unitConversion(); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    // Basic arithmetic operations
    static void basicArithmetic() {
        System.out.println("\n--- Basic Arithmetic ---");
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("Select operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.print("Enter your choice: ");
        int op = sc.nextInt();

        double result = 0;
        switch (op) {
            case 1: result = a + b; break;
            case 2: result = a - b; break;
            case 3: result = a * b; break;
            case 4:
                if (b != 0) result = a / b;
                else {
                    System.out.println("Error: Division by zero!");
                    return;
                }
                break;
            default:
                System.out.println("Invalid operation!");
                return;
        }
        System.out.println("Result = " + result);
    }

    // Scientific operations
    static void scientificCalc() {
        System.out.println("\n--- Scientific Calculations ---");
        System.out.println("1. Square Root");
        System.out.println("2. Exponentiation (a^b)");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter number: ");
                double num = sc.nextDouble();
                if (num < 0)
                    System.out.println("Error: Cannot find square root of negative number!");
                else
                    System.out.println("Square Root = " + Math.sqrt(num));
                break;

            case 2:
                System.out.print("Enter base: ");
                double base = sc.nextDouble();
                System.out.print("Enter exponent: ");
                double exp = sc.nextDouble();
                System.out.println("Result = " + Math.pow(base, exp));
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }

    // Unit conversions (Temperature + Currency)
    static void unitConversion() {
        System.out.println("\n--- Unit Conversions ---");
        System.out.println("1. Temperature (Celsius ↔ Fahrenheit)");
        System.out.println("2. Currency (INR ↔ USD)");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("1. Celsius to Fahrenheit");
                System.out.println("2. Fahrenheit to Celsius");
                System.out.print("Enter your choice: ");
                int tempChoice = sc.nextInt();

                if (tempChoice == 1) {
                    System.out.print("Enter temperature in Celsius: ");
                    double c = sc.nextDouble();
                    double f = (c * 9 / 5) + 32;
                    System.out.println("Fahrenheit = " + f);
                } else if (tempChoice == 2) {
                    System.out.print("Enter temperature in Fahrenheit: ");
                    double f = sc.nextDouble();
                    double c = (f - 32) * 5 / 9;
                    System.out.println("Celsius = " + c);
                } else {
                    System.out.println("Invalid choice!");
                }
                break;

            case 2:
                System.out.println("1. INR to USD");
                System.out.println("2. USD to INR");
                System.out.print("Enter your choice: ");
                int currChoice = sc.nextInt();

                final double rate = 84.0; // Example conversion rate (1 USD = 84 INR)

                if (currChoice == 1) {
                    System.out.print("Enter amount in INR: ");
                    double inr = sc.nextDouble();
                    System.out.println("USD = " + (inr / rate));
                } else if (currChoice == 2) {
                    System.out.print("Enter amount in USD: ");
                    double usd = sc.nextDouble();
                    System.out.println("INR = " + (usd * rate));
                } else {
                    System.out.println("Invalid choice!");
                }
                break;

            default:
                System.out.println("Invalid option!");
        }
    }
}
