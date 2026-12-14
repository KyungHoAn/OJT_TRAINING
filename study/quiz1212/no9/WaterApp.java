package quiz1212.no9;

public class WaterApp {

    int[] amounts;

    public WaterApp(int[] amounts) {
        this.amounts = amounts;
    }
    public static int sum(int[] amounts) {

        int total = 0;

        for (int i = 0; i < amounts.length; i++) {
            total += amounts[i];
        }

        return total;
    }
    public static int countGoalDays(int[] amounts, int goal) {

        int count = 0;

        for (int i = 0; i < amounts.length; i++) {

            if (amounts[i] >= goal) {
                count++;
            }
        }

        return count;
    }
    public static void printDaily(int[] amounts) {

        for (int i = 0; i < amounts.length; i++) {

            System.out.println((i + 1) + "일차: " + amounts[i] + "ml");
        }
    }










    public static void main(String[] args) {

        int[] amounts = {1000, 1500, 2000, 1200,1800, 1500,1500};

        WaterApp water = new WaterApp(amounts);

        water.printDaily (water.amounts);

        int total = water.sum(water.amounts);
        System.out.println("합계: " + total + "ml");

        double average = (double) total / water.amounts.length;
        System.out.printf("평균: %.1fml%n", average);

        int goalDays = water.countGoalDays(water.amounts, 1500);
        System.out.println("목표 달성: " + goalDays + "일");
    }
}
