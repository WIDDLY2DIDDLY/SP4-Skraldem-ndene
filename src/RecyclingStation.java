import java.util.ArrayList;

public class RecyclingStation {

    private String name;
    private String address;
    private ArrayList<Container> containers = new ArrayList<>();

    public RecyclingStation(String name, String address) {
        this.name = name;
        this.address = address;
    }

    @Override
    public String toString() {
        return name + ", " + address;
    }

    ArrayList<Admin> admins = new ArrayList<>();
}
