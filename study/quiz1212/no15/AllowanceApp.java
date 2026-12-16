package quiz1212.no15;



public class AllowanceApp {

    public static void main(String[] args) {
        Allowance allowance = new Allowance(10000);
        int[] expenses = {3000, 5000, 4000, 0, 1000};
        int count = 0;

        for (int i = 0; i < expenses.length; i++) {
            boolean result = allowance.spend(expenses[i]);
            if (result == true) {
                count++;
                System.out.println(expenses[i] + "원: 성공 / 잔액 " + allowance.getBalance() + "원");
            } else {
                System.out.println(expenses[i] + "원: 실패 / 잔액 " + allowance.getBalance() + "원");
            }

        }

        System.out.println("성공한 지출: " + count + "건");
    }
}

