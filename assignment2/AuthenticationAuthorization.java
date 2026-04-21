import java.io.*;
import java.util.*;

class User {
    String password;
    List<String> permissions;

    // Constructor
    User(String password, List<String> permissions) {
        this.password = password;
        this.permissions = permissions;
    }
}

public class AuthenticationAuthorization {

    // Method to authenticate user
    public static User authenticateUser(Map<String, User> users, Scanner sc) {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (users.containsKey(username)) {
            User user = users.get(username);
            if (user.password.equals(password)) {
                System.out.println("\nWelcome " + username + "!");
                return user;
            } else {
                System.out.println("Incorrect password!");
            }
        } else {
            System.out.println("Username not found!");
        }
        return null;
    }

    // Method to display menu and handle authorization
    public static void handleFileActions(User user, Scanner sc) {
        String fileName = "sample_file.txt";
        while (true) {
            System.out.println("\nChoose an action:");
            System.out.println("1. Read File");
            System.out.println("2. Write to File");
            System.out.println("3. Execute Command");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    if (user.permissions.contains("read")) {
                        readFile(fileName);
                    } else {
                        System.out.println("You do NOT have permission to read the file.");
                    }
                    break;
                case "2":
                    if (user.permissions.contains("write")) {
                        System.out.print("Enter data to write: ");
                        String data = sc.nextLine();
                        writeFile(fileName, data);
                    } else {
                        System.out.println("You do NOT have permission to write to the file.");
                    }
                    break;
                case "3":
                    if (user.permissions.contains("execute")) {
                        System.out.println("Executing dummy command... Success!");
                    } else {
                        System.out.println("You do NOT have permission to execute.");
                    }
                    break;
                case "4":
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Method to read file
    public static void readFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            System.out.println("\nFile Content:");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Method to write to file
    public static void writeFile(String fileName, String data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(data);
            bw.newLine();
            System.out.println("Data written successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Sample users with permissions
        Map<String, User> users = new HashMap<>();
        users.put("admin", new User("admin123", Arrays.asList("read", "write", "execute")));
        users.put("guest", new User("guest123", Arrays.asList("read")));

        Scanner sc = new Scanner(System.in);

        User loggedInUser = authenticateUser(users, sc);
        if (loggedInUser != null) {
            System.out.println("Your permissions: " + loggedInUser.permissions);
            handleFileActions(loggedInUser, sc);
        } else {
            System.out.println("Authentication failed. Exiting program.");
        }

        sc.close();
    }
}