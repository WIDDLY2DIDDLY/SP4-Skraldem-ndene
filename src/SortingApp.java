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
        stations.clear();
        try {
            String[] lines = FileIO.readData("data/RecyclingStation").split("\n");

            for (int i = 1; i < lines.length; i++) {
                String[] parts = lines[i].split(";");
                RecyclingStation station = new RecyclingStation(parts[0], parts[1]);


                //Siden vi ved at det altid er containers efter anden ; seperation, starter vi så også dér til container loop creations
                for (int c = 2; c < parts.length; c++) {
                    String[] containerData = parts[c].split(","); //"Number, Color, Category, posX, posY"

                    int number = Integer.parseInt(containerData[0].trim());
                    String color = containerData[1].trim();
                    Category category = Category.valueOf(containerData[2].toUpperCase().trim());
                    double posX = Double.parseDouble(containerData[3].trim());
                    double posY = Double.parseDouble(containerData[4].trim());

                    station.addContainer(number, color, category, posX, posY);
                }

                stations.add(station);

            }
            if (!stations.isEmpty()) {
                currentStation = stations.get(0);
            }
            System.out.println("Genbrugspladser indlæst.");
        } catch (FileNotFoundException e) {
            System.out.println("Could not find the recycling station file.");
        }
    }

    public ArrayList<RecyclingStation> getStations() {
        return stations;
    }

    public RecyclingStation getCurrentStation() {
        return currentStation;
    }

    public void selectStation(RecyclingStation station) {
        currentStation = station;
    }

    public void newTrashList() {
        trashList = new TrashList();
        trashLists.add(trashList);
    }

    public void saveTrashList() {
        StringBuilder data = new StringBuilder();

        for (TrashList list : trashLists) {
            if (list.getWasteList().isEmpty()) {
                continue;
            }
            data.append("#LIST\n");

            for (Waste waste : list.getWasteList()) {
                data.append(waste.getWaste()).append(";");

                if (waste.getCategory() != null) {
                    data.append(waste.getCategory().name());
                }

                data.append("\n");
            }
            data.append("#END\n");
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
            trashLists.clear();
            TrashList currentList = null;
            String[] lines = data.split("\n");

            for (String line : lines) {
                if (line.equals("#LIST")) {
                    currentList = new TrashList();
                    trashLists.add(currentList);
                } else if (line.equals("#END")) {
                    currentList = null;
                } else if (currentList != null && !line.isEmpty()) {
                    // Kategorien står efter det SIDSTE semikolon. Så kan affald med ";" i navnet
                    // (fx "Maling; halvtom") stadig indlæses, i stedet for at appen crasher ved opstart.
                    int separator = line.lastIndexOf(';');
                    if (separator == -1) {
                        currentList.addWaste(line, null);
                    } else {
                        String waste = line.substring(0, separator);
                        String categoryName = line.substring(separator + 1).trim();
                        currentList.addWaste(waste, parseCategory(categoryName));
                    }
                }
            }
            if (!trashLists.isEmpty()) {
                trashList = trashLists.get(0);
            }
            System.out.println("Affaldslister indlæst.");
        } catch (FileNotFoundException e) {
            System.out.println("Kunne ikke indlæse affaldsliste filen.");
        }
    }

    // Tom eller ukendt kategori giver null (= ikke sorteret endnu), så én dårlig linje ikke stopper appen
    private Category parseCategory(String categoryName) {
        if (categoryName.isEmpty()) {
            return null;
        }
        try {
            return Category.valueOf(categoryName);
        } catch (IllegalArgumentException e) {
            System.out.println("Ukendt kategori i affaldslisten: " + categoryName);
            return null;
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

    public void sortTrashList() {
        for (Waste waste : trashList.getWasteList()) {
            if (waste.getCategory() != null) {
                continue;
            }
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
        HashMap<String, Admin> admins = fileIO.readAdminData("data/AdminLogIn");

        Admin searchedAdmin = admins.get(username);

        if (searchedAdmin != null && searchedAdmin.getPassword().equals(password)) {
            this.admin = searchedAdmin;
            for (RecyclingStation station : stations) {
                if (station.getAddress().equalsIgnoreCase(searchedAdmin.getAddress())) {
                    this.currentStation = station;
                    break;
                }
            }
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



