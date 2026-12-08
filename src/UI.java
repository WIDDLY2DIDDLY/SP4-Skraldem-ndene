import java.util.Scanner;

public class UI {
    private Scanner input = new Scanner(System.in);

    boolean shutdown = false;

    public void displayUI() {
        System.out.println("Welcome to the sorting app!");
        while (!shutdown) {
            showOptions();
        }
    }

    private void showOptions() {
        System.out.println("0. Exit");

        int choice = readChoice();

        switch (choice) {
            case 0:
                exitApp();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private int readChoice() {
        while (!input.hasNextInt()) {
            System.out.println("Please input a number.");
            input.nextLine();
        }
        int choice = input.nextInt();
        input.nextLine();
        return choice;
    }

    public void exitApp() {
        input.close();
        shutdown = true;
        System.out.println("The sorting app has been shut down");
        System.exit(0);
    }
}
