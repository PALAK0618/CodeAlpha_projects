import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public static void savePortfolio(User user) {

        try {

            FileWriter writer =
                    new FileWriter("portfolio.txt");

            writer.write(
                    "User : " +
                    user.getName() +
                    "\nBalance : " +
                    user.getPortfolio().getCashBalance()
            );

            writer.close();

            System.out.println("Portfolio Saved.");

        } catch(IOException e) {
            System.out.println("Error Saving File");
        }
    }
}

