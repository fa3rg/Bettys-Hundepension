import org.jdbi.v3.core.Jdbi;
import java.util.Scanner;

public class Main {

    /**
     * Established a connection to a local database
     */
    static Jdbi jdbi = Jdbi.create(
            "jdbc:sqlserver://localhost:1433;" +
                    "databaseName=db_Betty;" + // Database name as it appears in SQL server
                    "encrypt=true;" +
                    "trustServerCertificate=true",
            "betty", // Username we set up in SQL
            "betty1234" // Password we set up in SQL
    );


    /**
     * Main for running the Java application
     * @param args
     */
    public static void main(String[] args){

        // create objects and call methods from here

        Scanner scanner = new Scanner(System.in);
        ValidateInput validator = new ValidateInput(scanner);
        WelcomeMenu menu = new WelcomeMenu(scanner, validator);
        menu.menuSelection();

    }

}
