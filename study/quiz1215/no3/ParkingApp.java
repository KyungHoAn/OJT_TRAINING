package quiz1215.no3;

public class ParkingApp {

	public static int calculateFee(int minutes){
    	if( minutes <= 30 ){
			return 0;
		}

		int time = minutes - 30;
		int fee = (time + 9) / 10 * 500;

		if(fee > 10000) {
			return 10000;
		}
		return fee;
	}



	public static void main(String[] args){
		System.out.println("20분: " + calculateFee(20) + "원");
		System.out.println("30분: " + calculateFee(30) + "원");
		System.out.println("31분: " + calculateFee(31) + "원");
		System.out.println("50분: " + calculateFee(50) + "원");
		System.out.println("51분: " + calculateFee(51) + "원");
		System.out.println("300분: " + calculateFee(300) + "원");
	}
}
