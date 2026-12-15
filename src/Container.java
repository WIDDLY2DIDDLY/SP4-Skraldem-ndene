public class Container {
    private int number;
    private String color;
    private Category category;
    private double[] position = new double[2];

    public Container(int number, String color, Category category, double posX, double posY){
        this.number = number;
        this.color = color;
        this.category = category;
        this.position[0] = posX;
        this.position[1] = posY;
    }

    public int getNumber(){
        return this.number;
    }

    public Category getCategory(){
        return this.category;
    }

    public void setCategory(Category input){
        this.category = input;
    }

    public void setPosition(double posX, double posY){
        this.position[0] = posX;
        this.position[1] = posY;
    }

    @Override
    public String toString(){
        return "Container nr= " + this.number + "\n" + "Container color= " + this.color + "\n" + "Container category=" + this.category;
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

    public double[] getPosition(){
        return position;
    }
}
