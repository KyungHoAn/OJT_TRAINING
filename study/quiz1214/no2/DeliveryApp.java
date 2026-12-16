package quiz1214.no2;

public class DeliveryApp {
    public static void main (String[] args) {
        String[] customers = {"민수", "지영", "현우", "수빈"};
        int[] orderAmounts = {12000, 35000, 30000, 8000};

        int sum = 0;
        for (int i = 0 ;i<orderAmounts.length ; i++){
            System.out.println(customers[i] + ": ");
            System.out.println("주문 " + orderAmounts[i]);


            int result = 0;

            if (orderAmounts[i]>=30000){
                result = 0;
            }else
                result = 3000;
            sum += (orderAmounts[i] + result);

            System.out.println("배송비 : "+result );
            System.out.println("결제 : " + (orderAmounts[i] + result) );
            System.out.println(" ");



        }

        System.out.println("전체 결제 금액 : " + sum);


    }
}
