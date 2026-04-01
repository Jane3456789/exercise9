import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;
public class AdminPanel {
    private List<RegisteredUsers> registeredUsersList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private UserService userService;
    private RentalService rentalService;
    public AdminPanel(UserService userService, RentalService rentalService) {
        this.userService = userService;
        this.rentalService = rentalService;
    }

    public void userManagementOptions() {
        while (true) {
            int choice;
            try{
            System.out.println("\nWelcome to E-Ryder Administrator Panel.");
            System.out.println("What do you want to do?");
            System.out.println("1. Add New Users");
            System.out.println("2. View Registered Users");
            System.out.println("3. Remove Registered Users");
            System.out.println("4. Update Registered Users");
            System.out.println("5. Demo the Bike Rental System");
            System.out.println("6. EXIT");
            System.out.print("Enter your choice: ");

                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please try again");
                continue;
            }

     switch (choice) {
                case 1:
                    userService.addNewUsers();
                    break;
                case 2:
                    userService.viewRegisteredUsers();
                    break;
                case 3:
                    System.out.print("Enter email address of user to remove: ");
                    String removeEmail = scanner.nextLine();
                    userService.removeRegisteredUsers(removeEmail);
                    break;
                case 4:
                    System.out.print("Enter email address of user to update: ");
                    String updateEmail = scanner.nextLine();
                    userService.updateRegisteredUsers(updateEmail);
                    break;
                case 5:
                    rentalService.simulateApplicationInput();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }
    }
}