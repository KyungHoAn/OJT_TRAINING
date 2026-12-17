package quiz1212.md1212.no8;

public class CalculatorApp {
	public static void main(String[] args){
		int result1 = calculate(7, 3, '+');
		int result2 = calculate(7, 3, '-');
		int result3 = calculate(7, 3, '*');
		int result4 = calculate(7, 3, '%');

		System.out.println("덧셈 : " + result1);
		System.out.println("뺄셈 : " + result2);
		System.out.println("곱셈 : " + result3);
		System.out.println("미지원 연산 : " + result4);
	}

	public static int calculate(int left, int right, char operator){

		switch (operator){
			case '+':
				return left + right;
			case '-':
				return left - right;
			case '*':
				return left * right;
			default:
				return 0;
		}
	}
}
