package quiz1212.no13;


public class Plant {

    private String name;
    private int height;

    public Plant(String name, int height) {
        this.name =name;
        this.height = height;
    }

    public boolean grow(int centimeters) {
        if (centimeters <= 0) {
            return false;
        }
        height+= centimeters;
        return true;
    }

    public int getHeight() {
        return height;
    }

    public void printInfo() {
        System.out.println(name + ": " + height + "cm");
    }
}

