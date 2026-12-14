package quiz1212.md1212.no10;

public class TemperatureRecordApp {
	public static void main(String[] args){
		int[] temperatures = {-5, 2, 4, 5,7, 8,15};

		int result = findMaxIndex(temperatures);

		System.out.println("최고기온 : " + temperatures[result] + "도");
		System.out.println("해당일차 : " + (result + 1 ) + "일차");
	}

	public static int findMaxIndex(int[] temperatures) {
		int max = 0;

		for (int i = 1; i < temperatures.length; i++) {
			if (temperatures[i] > temperatures[max]) {
				max = i;
			}
		}
		return max;
	}
}
