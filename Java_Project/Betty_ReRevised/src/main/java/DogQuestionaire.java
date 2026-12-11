/**
 * The dog class verifies that a dog meets all requirements before it can be registered.
 * If the requirements are not met, the registration process will stop.
 *
 * If all requirements are met, the dog can be registered.
 * The user will then enter information about the dog.
 */

import java.util.Scanner;

public class DogQuestionaire {

    private final Scanner scanner;
    private final ValidateInput validator;

    boolean vaccinated;
    boolean fleaTreated;
    boolean insured;

    String name;
    int age;
    String breed;
    String specialNeeds;

    String preferredVet;
    double weight;
    int expectedDuration;

    public DogQuestionaire(Scanner scanner, ValidateInput validator){
        this.scanner = scanner;
        this.validator = validator;
    }

    //Verifies that the dog meets all registration requirements
    public boolean verifyRequirements(){
        System.out.println("\nBefore registering a dog, please answer the following questions. Y for Yes and N for No.");
        System.out.println("Please note: All requirements must be met in order to register a dog.");
        System.out.println("-------------------------------------------------------------------------------");

        //Checks whether the dog is vaccinated, flea-treated and insured
        System.out.println("Is the dog vaccinated? (Y/N): ");
        String answer = scanner.next();
        while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")){
            System.out.println("Invalid answer. Please enter Y or N.");
            answer = scanner.next();
        }

        if (answer.equalsIgnoreCase("Y")){
            vaccinated = true;
        }
        else if (answer.equalsIgnoreCase("N")){
            vaccinated = false;
            System.out.println("Unfortunately, the dog does not meet all requirements and cannot be registered.");
            System.out.println("\nReturning to menu selections");
            return false;
        }

        System.out.println("Is the dog flea-treated? (Y/N): ");
        answer = scanner.next();
        while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")){
            System.out.println("Invalid answer. Please enter Y or N.");
            answer = scanner.next();
        }

        if (answer.equalsIgnoreCase("Y")){
            fleaTreated = true;
        }
        else if (answer.equalsIgnoreCase("N")){
            fleaTreated = false;
            System.out.println("Unfortunately, the dog does not meet all requirements and cannot be registered.");
            System.out.println("\nReturning to menu selections");
            return false;
        }

        System.out.println("Is the dog insured? (Y/N): ");
        answer = scanner.next();
        while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")){
            System.out.println("Invalid answer. Please enter Y or N.");
            answer = scanner.next();
        }

        if (answer.equalsIgnoreCase("Y")){
            insured = true;
        }
        else if (answer.equalsIgnoreCase("N")){
            insured = false;
            System.out.println("Unfortunately, the dog does not meet all requirements and cannot be registered.");
            System.out.println("\nReturning to menu selections");
            return false;
        }

        System.out.println("\nThe dog meets all requirements and can now be registered in the next step.");
        scanner.nextLine();
        System.out.println("\nProceed to enter the Dog's information to the Database for registration.\n");

        SQL sql;
        sql = new SQL(scanner, validator);
        sql.promptForDogInfo();

        return true;
    }

    /*
    //Registers the dog's personal information
    public void registerDog(){
        Scanner in = new Scanner(System.in);
        System.out.println("Please fill out the following: ");

        System.out.println("Name of the dog: ");
        name = in.nextLine();

        System.out.println("Age: ");
        age = in.nextInt();
        in.nextLine();
        while (age < 0){
            System.out.println("Please enter a valid age.");
            age = in.nextInt();
        }

        System.out.println("Breed of the dog: ");
        breed = in.nextLine();

        System.out.println("Does the dog have any special needs? \n" + "Y = yes and N = No");
        String answer = in.nextLine();
        while (!answer.equalsIgnoreCase("Y") && !answer.equalsIgnoreCase("N")){
            System.out.println("Invalid answer. Please enter Y or N.");
            answer = in.nextLine();
        }

        if (answer.equalsIgnoreCase("Y")){
            System.out.println("Please describe the dog's special needs: ");
            specialNeeds = in.nextLine();
            System.out.println("The dog's special needs have been saved. ");
        } else if (answer.equalsIgnoreCase("N")) {
            specialNeeds = "None";
            System.out.println("No special needs registered.");
        }

        System.out.println("What is the dog's preferred veterinarian? ");
        preferredVet = in.nextLine();

        System.out.println("What is the dog's weight in kg? ");
        weight = in.nextDouble();
        while(weight <= 0){
            System.out.println("Please enter a valid weight.");
            weight = in.nextDouble();
        }

        System.out.println("How many days is the dog expected to stay?");
        expectedDuration = in.nextInt();
        while(expectedDuration <= 0){
            System.out.println("Please enter a valid number.");
            expectedDuration = in.nextInt();
        }
        System.out.println("The dog's information has been registered.");
    }
     */
}