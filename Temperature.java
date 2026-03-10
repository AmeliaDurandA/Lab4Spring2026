import java.util.Scanner;
/**
 * This java app will include char-based selection statements, as well as 
 * String input selection statements. They will function as a program designed
 * to convert temperatures from celsius to fahrenheit, and in reverse order.
 *
 * @author Amelia Durand.
 * @version v1.1, 3/9/202
 */
public class Temperature
{
   public static void main(String[] args) {

        // vars section
        double inputTemp;
        double outputTemp;
        char inputUnit;
        String answer;

        // create Scanner object to read from keyboard
        Scanner keyboard = new Scanner(System.in);

        do {

            // prompt user
            System.out.print("Enter a temperature followed by a space and unit (example: 100 F): ");

            // get temperature and unit
            inputTemp = keyboard.nextDouble();
            inputUnit = Character.toUpperCase(keyboard.next().charAt(0));

            // while loop pit
            while (!(inputUnit == 'F' || inputUnit == 'C')) {
                System.out.print("Invalid unit. Please enter C or F: ");
                inputUnit = Character.toUpperCase(keyboard.next().charAt(0));
            }

            // conversion selection
            if (inputUnit == 'F') {
                

                // convert Fahrenheit to Celsius
                outputTemp = (inputTemp - 32) * 5.0 / 9.0;

                System.out.printf("%.1f F converts to %.1f C\n", inputTemp, outputTemp);

            } else {

                // convert Celsius to Fahrenheit
                outputTemp = inputTemp * 9.0 / 5.0 + 32;

                System.out.printf("%.1f C converts to %.1f F\n", inputTemp, outputTemp);
            }

            // ask user if they want to repeat
            System.out.print("Do you want to compute another temperature? (yes/no): ");
            answer = keyboard.next();

        } while (answer.equalsIgnoreCase("yes"));

        System.out.println("Program ended.");

    }
} 