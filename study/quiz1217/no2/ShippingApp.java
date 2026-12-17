package quiz1217.no2;

public class ShippingApp {


	// weight 택배 무게 , calculateFee -> 요금 계산하는 기능 , printResult -> 계산 결과 출력
	public static int calculateFee(int weight){
		if( weight <= 0	 || weight > 5){
			return -1;
		}
		if(weight <= 1){
			return 3000;
		}

		if(weight <= 3){
			return 5000;
		}
			return 7000;
	}

	public static void printResult(int weight) {
		int fee = calculateFee(weight);

		if(fee == -1){
			System.out.println(weight + " kg : 접수 불가");
		}else {
			System.out.println(weight + " kg : " + fee + "원");
		}
	}

	public static void main(String[] args){
		printResult(1);
		printResult(2);
		printResult(5);
		printResult(6);
		printResult(0);
	}
}
