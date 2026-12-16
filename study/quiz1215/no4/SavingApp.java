package quiz1215.no4;

public class SavingApp {
    public static void main(String[] args) {
        int target = 100000;
        int firstDeposit = 10000;
        int increase = 5000;

        int total = 0;


        for (int week = 1; total < target; week++) {

            total += firstDeposit;

            System.out.println(week + " 주차: 저축 " + firstDeposit + "원 / 누적 " + total + " 원");


            firstDeposit  += increase;

            if (total >= target){
                System.out.println("목포달성 " + week  + " 주차");

            }
        }
    }
}
