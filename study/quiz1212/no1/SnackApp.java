package quiz1212.no1;

public class SnackApp {
    public static void main(String[] args){
        int snack = 1500;
        int drink = 2000;
        int money = 10000;
        int change = money - ((snack*3) + (drink*2));

        System.out.println("과자 금액 : " + snack*3);
        System.out.println("음료 금액 : " + drink*2);
        System.out.println("전체 금액 : " + ((snack*3) + (drink*2)));
        System.out.println("거스름돈 : " + change);
    }
}
