import java.time.LocalDate;
import java.util.Scanner;

public class SQL {

    // Declaring a scanner variable
    private final Scanner scanner;

    // Declaring an instance variable for our input validator
    private final ValidateInput validator;

    /**
     * Constructor for creating an SQL object/instance
     * @param scanner
     */
    public SQL(Scanner scanner, ValidateInput validator){
        this.scanner = scanner;
        this.validator = validator;
    }

    /**
     * Method for inserting into a specific table in the database (tbl_dog)
     * The method takes a Dog-object as argument
     */
    public void insertDogData(Dog dog) {

        Main.jdbi.useHandle(handle -> {

            handle.execute("""
                INSERT INTO tbl_dog
                (fld_dogID, fld_name, fld_age, fld_race,
                fld_preferredMeal, fld_vaccinated, fld_insured,
                fld_fleaTreated, fld_specialNeedInfo, fld_weight,
                fld_ownerID, fld_vetID, fld_expectedStayDuration)

                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? ,?)
                """,
                    dog.getDogID(),
                    dog.getName(),
                    dog.getAge(),
                    dog.getRace(),
                    dog.getPreferredMeal(),
                    dog.isVaccinated(),
                    dog.isInsured(),
                    dog.isFleaTreated(),
                    dog.getSpecialNeeds(),
                    dog.getWeight(),
                    dog.getOwnerID(),
                    dog.getVetID(),
                    dog.getExpectedStayDuration()
            );

        });
    }

    /**
     * Method for inserting into a specific table in the database (tbl_walk)
     * The method takes a Walk-object as argument
     */
    public void insertWalkData(Walk walk) {

        Main.jdbi.useHandle(handle -> {

            handle.execute("""
            INSERT INTO tbl_walk
            (fld_walkID, fld_duration, fld_date, fld_distance, fld_dogID)

            VALUES (?, ?, ?, ?, ?)
            """,
                    walk.getWalkID(),
                    walk.getDuration(),
                    walk.getDate(),
                    walk.getDistance(),
                    walk.getDogID()
            );

        });
    }

    /**
     * Method for prompting the user for input to the dog entry in the database
     * (tbl_dog) and declaring the variables via scanner input
     */
    public void promptForDogInfo() {

        int dogID = validator.validateInteger("Enter Dog ID: ");

        System.out.print("Enter dog's name: ");
        String name = scanner.nextLine();

        int age = validator.validateInteger("Enter dog's age: ");

        System.out.print("Enter dog's race: ");
        String race = scanner.nextLine();

        System.out.print("Enter preferred meal: ");
        String preferredMeal = scanner.nextLine();

        boolean vaccinated = validator.validateBoolean("Is the dog vaccinated? (true/false): ");

        boolean insured = validator.validateBoolean("Is the dog insured? (true/false): ");

        boolean fleaTreated = validator.validateBoolean("Has the dog been treated for fleas?" +
                "true/false?");

        System.out.print("Enter special needs: ");
        String specialNeeds = scanner.nextLine();

        float weight = validator.validateFloat("Enter the dog's weight (kg): ");

        int ownerID = validator.validateInteger("Enter owner ID: ");

        int vetID = validator.validateInteger("Enter vet ID: ");

        int expectedStayDuration = validator.validateInteger("Enter the expected duration" +
                " of the stay " +
                "(in number of days): ");

        // Create Dog object
        Dog dog = new Dog(
                dogID, name, age, race, preferredMeal,
                vaccinated, insured, fleaTreated,
                specialNeeds, weight, ownerID, vetID, expectedStayDuration
        );

        // Insert Dog object into database
        insertDogData(dog);

        System.out.println("\nDog has been entered correctly");
    }

    /**
     * Method for prompting the user for input to the dog entry in the database
     * (tbl_walk) and declaring the variables via scanner input
     */
    public void promptForWalkInfo() {

        int walkID = validator.validateInteger("Enter walk ID: ");

        float duration = validator.validateFloat("Enter walk duration (hh.mm): ");

        LocalDate date = validator.validateDate("Please enter the date of the walk: ");

        float distance = validator.validateFloat("Enter walk distance (Km): ");

        int dogID = validator.validateInteger("Enter dog ID: ");

        // Create Walk object
        Walk walk = new Walk(
                walkID, duration, date, distance, dogID
        );

        // Insert Walk object into database
        insertWalkData(walk);

        System.out.println("\nWalk information has been entered correctly");
    }

    /**
     * Searches the database for all information on file for a dog with a given dogID
     */
    public Dog searchForDogInfo() {

        int dogID = validator.validateInteger("Enter Dog ID: ");

        Dog dog = Main.jdbi.withHandle(handle -> {

            // Runs the SQL query and supplies the fld_names with an
            // alias that matches our Dog Class' instance-variables
            return handle.createQuery("""
                SELECT
                    fld_dogid AS dogID,
                    fld_name AS name,
                    fld_age AS age,
                    fld_race AS race,
                    fld_preferredmeal AS preferredMeal,
                    fld_vaccinated AS vaccinated,
                    fld_insured AS insured,
                    fld_fleatreated AS fleaTreated,
                    fld_specialneedinfo AS specialNeeds,
                    fld_weight AS weight,
                    fld_ownerid AS ownerID,
                    fld_vetid AS vetID,
                    fld_expectedstayduration AS expectedStayDuration
                FROM tbl_dog
                WHERE fld_dogid = :dogID
                """)

                    // Tells jdbi to store our user input in the placeholder "dogID"
                    .bind("dogID", dogID)

                    // Automatically creates a new Dog instance and populates it with the query-results
                    // using setters from the Dog Class
                    .mapToBean(Dog.class)

                    // Tells jdbi that we only expect one dog (optional - exist / no exist)
                    .findOne()

                    // If the optional dog exists return it. Else return null
                    .orElse(null);
        });

        return dog;

    }

    /**
     * Runs searchForDogInfo() and displays the results in the console
     */
    public void showDogSearchResults(){

        // searches for, and returns a dog
        Dog dog = searchForDogInfo();

        // Displays search result in the console
        if (dog != null) {

            System.out.println("\n--- Dog Information ---");

            System.out.println("Dog ID: " + dog.getDogID());
            System.out.println("Name: " + dog.getName());
            System.out.println("Age: " + dog.getAge());
            System.out.println("Race: " + dog.getRace());
            System.out.println("Preferred Meal: " + dog.getPreferredMeal());
            System.out.println("Vaccinated: " + dog.isVaccinated());
            System.out.println("Insured: " + dog.isInsured());
            System.out.println("Flea treated: " + dog.isFleaTreated());
            System.out.println("Special needs: " + dog.getSpecialNeeds());
            System.out.println("Weight: " + dog.getWeight());
            System.out.println("Owner ID: " + dog.getOwnerID());
            System.out.println("Vet ID: " + dog.getVetID());
            System.out.println("Expected duration of stay (in number of days): "
                    + dog.getExpectedStayDuration());
            System.out.println("-----------------------");

        } else {
            System.out.println("\nSorry, No such dog found on file ☹");
            System.out.println("Returning to menu.");
        }

    }

}
