import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n PRINT STRING ANALYSIS ");
            System.out.println("1) Analyze string");
            System.out.println("0) Exit");
            System.out.print("Option: ");
            String opt = sc.nextLine().trim();

            if (opt.equals("0")) {
                System.out.println("Finishing program");
                break;
            }

            if (opt.equals("1")) {


                System.out.println("\nExample: \"Hello\" + name + \", you have \" + %d + \" messages.\" \n Remember to use the plus between the words");
                System.out.print("Enter the string: ");
                String entrada = sc.nextLine();

                try {
                    // Convert text to tokens
                    List<TokenPrint> tokens = printChainAnalizer.tokenfy(entrada);

                    System.out.println("\nGenerated tokens:");
                    for (TokenPrint t : tokens) {
                        System.out.println("  " + t);
                    }

                    System.out.print("\nShow step-by-step analysis? (yes/no): ");
                    String answer = sc.nextLine().trim().toLowerCase();

                    boolean stepByStep;
                    boolean showAscii;

                    if (answer.equals("yes")) {
                        stepByStep = true;
                        showAscii = true;
                    } else {
                        stepByStep = false;
                        showAscii = false;
                    }

                    boolean valid = printChainAnalizer.validate(tokens, stepByStep, showAscii);

                    if (valid) {
                        System.out.println("\nResult: Valid string");
                    } else {
                        System.out.println("\nResult: Invalid string");
                    }

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }

        sc.close();
    }
}