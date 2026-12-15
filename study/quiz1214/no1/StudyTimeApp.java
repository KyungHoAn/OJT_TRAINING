package quiz1214.no1;

public class StudyTimeApp {
    public static void main(String[] args) {
        int[] minutes = {40, 60, 30, 90, 0, 120, 80};

        int sum = 0;
        int total = 0;


        for (int i = 0; i < minutes.length; i++) {
            System.out.println(i + 1 + "일차 " + minutes[i] + "분");
            sum += minutes[i];


            if (minutes[i] >= 60) {
                total += 1;
            }



        }
        System.out.println(sum + "분");
        System.out.println((float) sum / 7 + "분");
        System.out.println(total + "일");


    }
}
