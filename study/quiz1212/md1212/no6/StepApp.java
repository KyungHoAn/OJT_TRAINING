package quiz1212.md1212.no6;

public class StepApp {
	public static void main(String[] args){
		int result = printProgress(3000, 10000);

		System.out.println("달성" + result + "일");
	}


	public static int printProgress(int dailySteps, int target){
	    int day = 0;
		int total = 0;

		while (total < target){
			day++;
			total = total + dailySteps;

			System.out.println(day + "일차 : " + total + "걸음");
		}
		return day;
	}
}
