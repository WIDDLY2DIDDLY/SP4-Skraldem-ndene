public class Container {
    private int number;
    private String color;
    private Category category;

    public Container(int number, String color, Category category){
        this.number = number;
        this.color = color;
        this.category = category;
    }

    public int getNumber(){
        return this.number;
    }

    public void setNumber(int input){
        this.number = input;
    }

    public String getColor(){
        return this.color;
    }

    public void setColor(String input){
        this.color = input;
    }

    public Category getCategory(){
        return this.category;
    }

    public void setCategory(Category input){
        this.category = input;
    }

    @Override
    public String toString(){
        return "Container nr= " + this.number + "\n" + "Container color= " + this.color + "\n" + "Container category=" + this.category;
    }
}
