package quiz1215.no3;

public class ParkingApp {
    static int calculateFee(int minutes){
        if (minutes <=30){
            return 0;
        }
        int timeover = minutes-30;

        int count = (timeover + 9) / 10;

        int total = count*500;

        if (total >= 10000){
            total = 10000;
        }
        return total;

    }

    public static void main(String[] args){
        System.out.println("20분 " + calculateFee(20) + " 분 ");
        System.out.println("30분 " + calculateFee(30) + " 분 ");
        System.out.println("31분 " + calculateFee(31) + " 분 ");
        System.out.println("50분 " + calculateFee(50) + " 분 ");
        System.out.println("51분 " + calculateFee(51) + " 분 ");
        System.out.println("300분 " + calculateFee(300) + " 분 ");
    }


}
