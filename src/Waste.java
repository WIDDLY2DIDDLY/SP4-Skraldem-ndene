public class Waste {

    private String waste;
    private Category category;

    public Waste(String waste, Category category) {
        this.waste = waste;
        this.category = category;

    }

    public String getWaste() {
        return waste;
    }
    public Category getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return waste;
    }
}
