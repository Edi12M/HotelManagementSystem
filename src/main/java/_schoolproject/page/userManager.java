import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class userManager {

    private static ArrayList<Staff> staff = new ArrayList<>();

    public static void loadUsersFromFile() {
        try {
            File file = new File("src/resources/users.txt");
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(" ");  // Split the line into username and password
                if (parts.length == 2) {
                    String username = parts[0];
                    String password = parts[1];
                    staff.add(new Staff(username, password)); // Add user to the ArrayList
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
            e.printStackTrace();
        }
    }

    // Check if the entered username and password match any user in the list
    public static boolean validateCredentials(String username, String password) {
        for (Staff s : staff) {
            if (s.valid(username, password)) {
                return true; // Valid credentials
            }
        }
        return false; // Invalid credentials
    }
}
