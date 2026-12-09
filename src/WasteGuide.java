import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;

public class WasteGuide {

    private HashMap<String, Category> guide = new HashMap<>();

    public WasteGuide() {
        load();
    }

    public void load() {
        try {
            String[] lines = FileIO.readData("data/WasteGuide").split("\n");
            for (int i = 1; i < lines.length; i++) {   // line 0 is the header
                String[] parts = lines[i].split(";");
                if (parts.length == 3) {
                    String waste = parts[0].toLowerCase();
                    Category category = Category.valueOf(parts[1]);
                    guide.put(waste, category);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Kunne ikke finde sorteringsguiden.");
        }
    }

    public Category lookup(String waste) {
        return guide.get(waste.toLowerCase());
    }

    public void add(String waste, Category category) {
        guide.put(waste.toLowerCase(), category);
        try {
            FileIO.writeData("data/WasteGuide", waste + ";" + category + ";AI\n", true);
        } catch (IOException e) {
            System.out.println("Kunne ikke gemme i sorteringsguiden.");
        }
    }
}
