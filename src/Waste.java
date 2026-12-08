public class Waste {

    private String waste;
    private Category category;

    public Waste(String waste, Category category) {
        this.waste = waste;
        this.category = category;

    }

    public Waste(String waste) {
        this.waste = waste;
        this.category = null;
    }

    public String getWaste() {
        return waste;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        if (category == null) {
            return waste;
        }
        return waste + "-" + category;
    }
}
