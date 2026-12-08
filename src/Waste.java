public class Waste {

    private String waste;
    private Categories category;

    public Waste(String waste, Categories category) {
        this.waste = waste;
        this.category = category;

    }

    public String getWaste() {
        return waste;
    }
    public Categories getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return waste;
    }
}
