package quiz1212.md1212.no15;

public class AllowanceApp {
	public static void main(String[] args) {
		Allowance allowance = new Allowance(10000);
		int[] expenses = {3000, 5000, 4000, 0, 1000};
		int successCount = 0;

		for (int amount : expenses) {
			boolean success = allowance.spend(amount);

			if (success) {
				successCount++;
			}

			String result = success ? "성공" : "실패";

			System.out.println(amount + "원: " + result
					+ " / 잔액 " + allowance.getBalance() + "원");
		}

		System.out.println("성공한 지출: " + successCount + "건");
	}
}
