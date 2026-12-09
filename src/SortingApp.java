import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.HashMap;


public class SortingApp {

    private ArrayList<RecyclingStation> stations = new ArrayList<>();
    private RecyclingStation currentStation;
    private TrashList trashList = new TrashList();
    private List<TrashList> trashLists = new ArrayList<>();
    private Admin admin;
    private WasteGuide wasteGuide = new WasteGuide();
    private AgentAPI agentAPI = new AgentAPI();

    public void loadStations() {
        try {
            String[] lines = FileIO.readData("data/RecyclingStation").split("\n");
            for (int i = 1; i < lines.length; i++) {
                String[] parts = lines[i].split(";");
                stations.add(new RecyclingStation(parts[0], parts[1]));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find the recycling station file.");
        }
    }

    public ArrayList<RecyclingStation> getStations() {
        return stations;
    }

    public void selectStation(RecyclingStation station) {
        currentStation = station;
    }

    public void newTrashList() {
        trashList = new TrashList();
        trashLists.add(trashList);
    }

    public void saveTrashList() {
        trashLists.removeIf(list -> list.getWasteList().isEmpty());
        StringBuilder data = new StringBuilder();

        data.append(trashLists.size()).append("\n");

        for (TrashList list : trashLists) {
            data.append(list.getWasteList().size()).append("\n");

            for (Waste waste : list.getWasteList()) {
                data.append(waste.getWaste()).append(";");

                if (waste.getCategory() != null) {
                    data.append(waste.getCategory().name());
                }

                data.append("\n");
            }
        }
        try {
            FileIO.writeData("data/TrashList", data.toString(), false);
            System.out.println("Affaldsliste gemt.");
        } catch (IOException e) {
            System.out.println("Kunne ikke gemme affaldsliste.");
        }
    }

    public void loadTrashList() {
        try {
            String data = FileIO.readData("data/TrashList");
            if (data.trim().isEmpty()) {
                return;
            }
            String[] lines = data.split("\n");
            trashLists.clear();
            int numberOfLists = Integer.parseInt(lines[0].trim());
            int lineIndex = 1;

            for (int i = 0; i < numberOfLists; i++) {
                TrashList currentList = new TrashList();
                int numberOfWaste = Integer.parseInt(lines[lineIndex].trim());
                lineIndex++;

                for (int j = 0; j < numberOfWaste; j++) {
                    String[] parts = lines[lineIndex].split(";", 2);

                    if (parts.length == 2 && !parts[1].isEmpty()) {
                        currentList.addWaste(parts[0], Category.valueOf(parts[1]));
                    } else {
                        currentList.addWaste(parts[0], null);
                    }
                    lineIndex++;
                }
                trashLists.add(currentList);
            }
            if (!trashLists.isEmpty()) {
                trashList = trashLists.get(0);
            }
            System.out.println("Affaldsliste indlæst.");
        } catch (FileNotFoundException e) {
            System.out.println("Kunne ikke indlæse affaldsliste filen");
        } catch (NumberFormatException e) {
            System.out.println("");
        }
    }

    public void showTrashList() {
        if (trashLists.isEmpty()) {
            System.out.println("Der findes ingen affaldsliste.");
            return;
        }
        for (int i = 0; i < trashLists.size(); i++) {
            System.out.println("Affaldsliste " + (i + 1));
        }
    }

    public void selectTrashList() {
        showTrashList();

        if (trashLists.isEmpty()) {
            return;
        }
        Scanner scan = new Scanner(System.in);

        System.out.println("Vælg affaldsliste:");

        int choice = scan.nextInt();

        if (choice >= 1 && choice <= trashLists.size()) {
            trashList = trashLists.get(choice - 1);
            System.out.println("Affaldsliste valgt.");
        } else {
            System.out.println("Ugyldigt valg.");
        }
    }

    public void sortTrashList() {
        for (Waste waste : trashList.getWasteList()) {
            Category category = wasteGuide.lookup(waste.getWaste());

            if (category == null) {
                category = agentAPI.askAI(waste.getWaste());

                if (category != Category.SPØRG_PERSONALET_PÅ_GENBRUGSPLADSEN) {
                    wasteGuide.add(waste.getWaste(), category);
                }
            }
            waste.setCategory(category);
        }
    }


    public boolean adminLogin(String username, String password) {
        FileIO fileIO = new FileIO();
        HashMap<String, Admin> admins = fileIO.readAdminData("data/AdminLogIn.csv");

        Admin searchedAdmin = admins.get(username);

        if (searchedAdmin != null && searchedAdmin.getPassword().equals(password)) {
            this.admin = searchedAdmin;
            return true;
        }

        return false;
    }

    public void adminLogout() {
        this.admin = null;
    }

    public boolean isAdminLoggedIn() {
        if (this.admin != null) {
            return true;
        }

        return false;
    }

    public List<TrashList> getTrashLists() {
        return trashLists;
    }

    public TrashList getTrashList() {
        return trashList;
    }

    public void selectTrashList(int index) {
        if (index >= 0 && index < trashLists.size()) {
            trashList = trashLists.get(index);
        }
    }
}



