package quiz1215.no2;

public class RideApp {


    public static void checkRide(int age, int height, boolean withGuardian) {
        if (height >= 120 && (age >= 10 || withGuardian == true)) {
            System.out.println("탑승 가눙");
        } else {
            System.out.println("탑승 불가");
        }
    }


    public static void main(String[] args){
        checkRide(12, 145, false);
        checkRide(9, 130, true);
        checkRide(9, 130, false);
        checkRide(15, 119, true);

    }
}


