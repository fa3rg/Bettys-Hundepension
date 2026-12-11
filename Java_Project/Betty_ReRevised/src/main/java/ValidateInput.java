import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ValidateInput {

    private final Scanner scanner;

    // Constructor with parameter
    public ValidateInput(Scanner scanner){
        this.scanner = scanner;
    }

    /**
     * Method for input validating. Validates whether an input is a positive integer (including zero)
     * @param prompt
     * @return
     */
    public int validateInteger(String prompt){

        while (true){

            System.out.println(prompt);

            try {

                int value = Integer.parseInt(scanner.nextLine());

                if(value >= 0){
                    return value;
                }
                else {
                    System.out.println("Please enter a positive number: ");
                }

            }
            catch (NumberFormatException e){
                System.out.println("Invalid input please enter a number: ");
            }

        }

    }

    /**
     * Validates a boolean and enforces an explicit "true" or "false" answer
     * @param prompt
     * @return
     */
    public boolean validateBoolean(String prompt){

        while (true){

            System.out.println(prompt);

            String value = scanner.nextLine().trim().toLowerCase();

            if (value.equals("true")){
                return true;
            }
            else if (value.equals("false")){
                return false;
            }
            else{
                System.out.println("Please enter [true] or [false]: ");
            }

        }

    }

    /**
     * Method for validating a float point number. Only positive numbers and no infinite
     * @param prompt
     * @return
     */
    public float validateFloat(String prompt){

        while (true){

            System.out.println(prompt);

            try {

                float value = Float.parseFloat(scanner.nextLine());

                if(Float.isFinite(value) && value > 0){
                    return value;
                }
                else{
                    System.out.println("Please enter a valid positive number: ");
                }
            }
            catch (NumberFormatException e){
                System.out.println("Invalid input! Please enter a positive number: ");
            }

        }

    }

    /**
     * Method for validating the user inputs a date in the correct format
     * @param prompt
     * @return
     */
    public LocalDate validateDate(String prompt) {

        while (true) {
            System.out.print(prompt);

            try {
                LocalDate date = LocalDate.parse(scanner.nextLine());

                return date;

            } catch (DateTimeParseException e) {
                System.out.println(
                        "Invalid date. Please use the format YYYY-MM-DD: "
                );
            }
        }
    }

}
