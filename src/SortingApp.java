import java.io.FileNotFoundException;
import java.util.ArrayList;


public class SortingApp {

    private ArrayList<RecyclingStation> stations = new ArrayList<>();
    private RecyclingStation currentStation;
    private TrashList trashList = new TrashList();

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
    }


}



