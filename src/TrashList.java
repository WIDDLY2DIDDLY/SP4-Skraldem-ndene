import java.util.ArrayList;
import java.util.List;

public class TrashList {

private List <Waste> wasteList;

public void TrashList(){
    wasteList = new ArrayList<>();
}

public void addWaste(String waste, Category category){
    Waste newWaste  = new Waste(waste, category);
    wasteList.add(newWaste);
}

public void removeWaste(String waste){
    for (int i = 0; i < wasteList.size(); i++){
        if (wasteList.get(i).getWaste().equalsIgnoreCase(waste));{
            wasteList.remove(i);
            return;
        }
    }
}

public void clearList(){
    wasteList.clear();
}

public List<Waste> getWasteList(){
    return wasteList;
}

}
