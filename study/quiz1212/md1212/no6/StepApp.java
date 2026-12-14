package quiz1212.md1212.no6;

public class StepApp {
	public static void main(String[] args){

		int result = test1(3000, 12000);

		System.out.println("달성" + result + " 일");

	}


	public static int test1(int daily, int and){
		int day = 0;
		int total = 0;

		while (total < and){

			day = day + 1;

			total = total + daily;

			System.out.println(day + "일차 : " + total + " 걸음");


		}
		return day;


	}
}
