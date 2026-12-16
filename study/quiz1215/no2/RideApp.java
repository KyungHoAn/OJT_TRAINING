package quiz1215.no2;

public class RideApp {
	int age;
	int height;
	boolean withGuardian;

	public static void checkRide(int age, int height, boolean withGuardian){
		if(height >= 120 && (age >= 10 || withGuardian == true)){
			System.out.println("탑승 렛츠고우");
		}else {
			System.out.println("유턴 고우");
		}
	}

	public static void main(String[] args) {
		checkRide(12, 145, false);
		checkRide(9, 130, true);
		checkRide(9, 130, false);
		checkRide(15, 119, true);
	}


}
