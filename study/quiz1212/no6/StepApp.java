package quiz1212.no6;

public class StepApp {

    public static int printProgress(int dailySteps, int target) {

        int day = 0;
        int totalSteps = 0;

        while (totalSteps < target) {

            day++;
            totalSteps+= dailySteps;

            System.out.println(day + "일차: " + totalSteps + "걸음");
        }

        return day;
    }

    public static void main(String[] args) {

        int result = printProgress(3000, 10000);

        System.out.println("달성: " + result + "일");
    }
}
