package quiz1214.md1214.no2;

public class DeliveryApp {
	public static void main(String[] args) {
		String[] customers = {"민수", "지영", "현우", "수빈"};
		int[] orderAmounts = {12000, 35000, 30000, 8000};

		int sum = 0;
		int total = 0;

		for(int i = 0; i < customers.length; i++) {
			int result = 0;
			if(orderAmounts[i] >= 30000) {
				result = 0;
			}else {
				result = 3000;
			}
			total += (orderAmounts[i] + result);
			System.out.println(customers[i] + ":  주문 " + orderAmounts[i] + " 원 " + result + "결제 " + (orderAmounts[i] + result));
		}

		System.out.println("전체 결제 금액 : " + total + "원");

	}
}