package quiz1216.no1;

public class TemperatureApp {

	public static double toFahrenheit(int celsius){
		double fahrenheit = celsius * 9.0 / 5 + 32;
		return fahrenheit;
	}

	public static void main(String[] args){
		int start = 0;
		int end = 40;
		int gap = 10;

		for(int i = start; i <= end; i+= gap) {
			double result = toFahrenheit(i);
			System.out.println(i + " 도" + result + " 도");
		}
	}
}
