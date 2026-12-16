package quiz1212.no13;



public class PlantApp {

    public static void main(String[] args) {
        Plant plant = new Plant("해바라기", 10);

        System.out.println("성장: " + plant.grow(3));
        System.out.println("성장: " + plant.grow(-2));
        System.out.println("성장: " + plant.grow(2));
        plant.printInfo();
    }
}

