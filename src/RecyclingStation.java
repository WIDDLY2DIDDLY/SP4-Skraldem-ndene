import java.util.ArrayList;
import java.util.List;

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


   private ArrayList<Admin> admins = new ArrayList<>();

    public void addContainer(int number, String color, Category category, double posX, double posY){
        containers.add(new Container(number, color, category, posX, posY));
    }

    public void addContainer (Category category){
        addContainer(0,"",category,0.0,0.0);
    }

    public void removeContainer(Container container){
        containers.remove(container);
    }

    public void moveContainer(Container container, double newX, double newY){
        container.setPosition(newX, newY);
    }


    public String getName(){
        return name;
    }

    public String getAddress(){
        return address;
    }

    public List<Container> getContainers(){
        return containers;
    }

}
