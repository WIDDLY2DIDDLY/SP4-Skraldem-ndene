
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;

public class WasteGuide {

    private HashMap<String, Category> guide = new HashMap<>();

    public WasteGuide() {
        load();
    }

    public void load() {
        try {
            String[] lines = FileIO.readData("data/WasteGuide").split("\\R");

            for (int i = 1; i < lines.length; i++) {
                String[] parts = lines[i].split(";", -1);

                if (parts.length == 3) {
                    String waste = parts[0].trim()
                            .replace("\uFEFF", "")
                            .toLowerCase(Locale.ROOT);

                    String categoryName = parts[1].trim();

                    try {
                        Category category = Category.valueOf(categoryName);
                        guide.put(waste, category);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Ukendt kategori i CSV: " + categoryName);
                    }
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Kunne ikke finde sorteringsguiden.");
        }
    }

    public Category lookup(String waste) {
        if (waste == null) {
            return null;
        }

        return guide.get(waste.trim().toLowerCase(Locale.ROOT));
    }

    public void add(String waste, Category category) {
        if (waste == null || category == null) {
            return;
        }

        guide.put(waste.trim().toLowerCase(Locale.ROOT), category);

        try {
            FileIO.writeData(
                    "data/WasteGuide",
                    waste.trim() + ";" + category + ";AI\n",
                    true
            );
        } catch (IOException e) {
            System.out.println("Kunne ikke gemme i sorteringsguiden.");
        }
    }
}
