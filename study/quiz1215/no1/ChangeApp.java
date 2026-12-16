package quiz1215.no1;

public class ChangeApp {
    public static void main(String[] args){
        int price = 6350;
        int paid = 10000;
        int change = paid - price;

        int thousand = change/1000;
        int thousandRemain = change%1000;
        int fiveHundred = thousandRemain/500;
        int fiveHundredRemain = thousandRemain%500;
        int hundred = fiveHundredRemain /100;
        int hundredRemain = fiveHundredRemain %100;
        int fifty = hundredRemain/50;


        System.out.println("거스름돈 : " + change);
        System.out.println("1000원 : " + thousand + " 개 ");
        System.out.println("500원 : " + fiveHundred + " 개 ");
        System.out.println("100원 : " + hundred + " 개 ");
        System.out.println("50원 : " + fifty + " 개 ");
    }
}
