import java.util.Scanner;
public class WelcomeMenu {

    private final Scanner scanner;

    private final ValidateInput validator;

    // Constructor
    public WelcomeMenu(Scanner scanner, ValidateInput validator){
        this.scanner = scanner;
        this.validator = validator;
    }

    /**
     * Method for displaying the initial menu
     */
    public void displayWelcomeMenu(){

        System.out.println("\n=== BETTY'S HUNDEPENSION ===");
        System.out.println("1. Create New Dog");
        System.out.println("2. Create New Walk");
        System.out.println("3. View Dog Information");
        System.out.println("4. Register Feeding");
        System.out.println("5. Print Event Log");
        System.out.println("Q. Quit Program");
        System.out.println("Enter your choice: ");

    }

    /**
     * Method for selecting an option from the menu
     * OBS only create and view dog is currently functional
      */
    public void menuSelection(){

        while (true){

            displayWelcomeMenu();

            if (scanner.hasNextInt()){

                int number = scanner.nextInt();
                scanner.nextLine();

                if (number==1){

                    System.out.println("Proceeding to create dog entry");

                    DogQuestionaire questionnaire = new DogQuestionaire(scanner, validator);
                    questionnaire.verifyRequirements();

                }
                else if(number==2){
                    System.out.println("Proceeding to log walk info");

                    SQL sql;
                    sql = new SQL(scanner, validator);
                    sql.promptForWalkInfo();

                }
                else if(number==3){

                    System.out.println("\nEnter the dog's ID tag to see all stored information\n");

                    SQL sql;
                    sql = new SQL(scanner, validator);
                    sql.showDogSearchResults();

                }
                else{
                    System.out.println("\nSorry Betty,");
                    System.out.println("Your IT department haven't implemented that feature yet!");
                    System.out.println("Option [1], [2] or [3] will have to do!");
                }
            }
            else {
                String quitPrompt = scanner.next();
                if (quitPrompt.equalsIgnoreCase("Q")){
                    System.out.println("Exiting program, goodbye!");
                    System.exit(0);
                }
                else{
                    System.out.println("["+ quitPrompt + "] is not a number.");
                    System.out.println("Please choose a valid option, or press [Q] to exit");
                }
            }
        }

    }


}
