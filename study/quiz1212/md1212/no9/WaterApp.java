package quiz1212.md1212.no9;

public class WaterApp {

	public static void main(String[] args) {

		int[] amounts = {1000, 1500, 2000, 1200, 1800, 1500, 1500};

		printDaily(amounts);

		System.out.println("합계 : " + sum(amounts) + "ml");;

		double avg = (double) sum(amounts) / amounts.length;
		System.out.println("평균 : " + avg + "ml");

		int count = countGoalDays(amounts, 150);
		System.out.println("목표 달성: " + count + "일");	}

	public static int sum(int[] amounts) {

		int total = 0;

		for (int i = 0; i < amounts.length; i++){
			total = total + amounts[i];
		}

		return total;
	}

	public static int countGoalDays(int[] amounts, int goal) {

		int count = 0;

		for(int i = 0; i < amounts.length; i++) {
			if (amounts[i] >= goal) {
				count += i;
			}
		}

		return count;
	}

	public static void printDaily(int[] amounts) {

		for (int i = 0; i < amounts.length; i++) {
			System.out.println((i + 1) + "일차: " + amounts[i] + "ml");
		}
	}
}