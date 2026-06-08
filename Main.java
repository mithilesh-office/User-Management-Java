import java.util.Scanner;

import model.User;
import notification.EmailService;
import notification.SimpleEmailService;
import repository.InMemoryUserRepository;
import repository.UserRepository;
import service.UserService;

public class Main {

    public static void main(String[] args) {

        UserRepository repository = new InMemoryUserRepository();
        UserService service = new UserService(repository);
        EmailService emailService = new SimpleEmailService();

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== USER MANAGEMENT SYSTEM =====");
            System.out.println("1. Create User");
            System.out.println("2. Read User");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. View All Users");
            System.out.println("6. Send Email");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter User ID: ");
                    int createId = scanner.nextInt();

                    scanner.nextLine(); 

                    System.out.print("Enter User Name: ");
                    String createName = scanner.nextLine();

                    service.createUser(
                            new User(createId, createName)
                        );

                    System.out.println("User Created Successfully");
                    break;

                case 2:
                    System.out.print("Enter User ID: ");
                    int readId = scanner.nextInt();

                    User user = service.getUser(readId);

                    if (user != null) {
                        System.out.println(user);
                    } else {
                        System.out.println("User Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter User ID: ");
                    int updateId = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();

                    service.updateUser(new User(updateId, newName));

                    System.out.println("User Updated Successfully!");
                    break;

                case 4:
                    System.out.print("Enter User ID: ");
                    int deleteId = scanner.nextInt();

                    service.deleteUser(deleteId);

                    System.out.println("User Deleted Successfully!");
                    break;

                case 5:
                    System.out.println("\nAll Users:");
                    service.getAllUsers();
                    break;

                case 6:
                    System.out.print("Enter User ID: ");
                    int emailId = scanner.nextInt();

                    User emailUser = service.getUser(emailId);

                    if (emailUser != null) {
                        emailService.sendEmail(emailUser);
                    } else {
                        System.out.println("User Not Found!");
                    }
                    break;

                case 7:
                    System.out.println("Exiting Application...");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}