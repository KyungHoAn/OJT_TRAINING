package quiz1212.md1212.no2;

public class ExerciseTimeApp {
	public static void main(String[] args) {
		System.out.println(convert(135));
		System.out.println(convert(60));
		System.out.println(convert(45));

	}

	public static String convert(int minutes){
    	int hour = minutes / 60;
		int minute = minutes % 60;

		String result = hour + "시간" + minute + "분";

		return result;
	}
}
