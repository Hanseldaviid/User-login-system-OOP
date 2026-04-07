import java.util.Scanner;


public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        //User system

        char letter;
        int option;

        UserSystem userSystem = new UserSystem();

        System.out.println("=== W E L C O M E ===");
        do {
            System.out.println("1) Register user: ");
            System.out.println("2) Login user: ");
            System.out.println("3) Exit");
            do {
                System.out.println("Select an option: (1-3) ");
                option = scanner.nextInt();
                scanner.nextLine();
                if (option <  1 || option > 3){
                    System.out.println("Invalid option. Try again");
                }
            }while (option < 1 || option > 3);

            switch (option){
                case 1:

                    System.out.println("R E G I S T E R    U S E R ");
                    System.out.println("Insert user name: ");
                    String userName = scanner.nextLine();
                    System.out.println("Insert password: ");
                    String password = scanner.nextLine();

                    userSystem.registerUser(userName,password);

                    break;
                case 2:

                    System.out.println("L O G I N    U S E R ");
                    System.out.println("Insert the user name: ");
                    String username = scanner.nextLine();
                    System.out.println("Insert the password: ");
                    String Password = scanner.nextLine();

                    userSystem.loginUser(username,Password);

                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option ");
                    break;
            }

            System.out.println("Do you want to try it again? (y/n) ");
            letter = scanner.next().charAt(0);
            scanner.nextLine();

        }while (letter == 'y' || letter == 'Y');

        System.out.println("Program finished. See you soon! ");


        scanner.close();
    }
}