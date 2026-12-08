import java.util.ArrayList;
import java.util.Scanner;

public class UI {
    private Scanner input = new Scanner(System.in);
    private SortingApp sortingApp = new SortingApp();

    boolean shutdown = false;

    public void displayUI() {
        System.out.println("Welcome to the sorting app!");
        sortingApp.loadStations();
        while (!shutdown) {
            showOptions();
        }
    }

    private void showOptions() {
        System.out.println("1. Choose recycling station");
        System.out.println("0. Exit");

        int choice = readChoice();

        switch (choice) {
            case 1:
                showStations();
                break;
            case 0:
                exitApp();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    public void showStations() {
        ArrayList<RecyclingStation> stations = sortingApp.getStations();
        for (int i = 0; i < stations.size(); i++) {
            System.out.println((i + 1) + ". " + stations.get(i));
        }

        int choice = readChoice();

        if (choice >= 1 && choice <= stations.size()) {
            sortingApp.selectStation(stations.get(choice - 1));
            System.out.println("You chose: " + stations.get(choice - 1));
        } else {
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
