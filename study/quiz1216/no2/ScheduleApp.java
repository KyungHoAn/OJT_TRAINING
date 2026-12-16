package quiz1216.no2;

public class ScheduleApp {

    public static String getSchedule(int day) {

        switch (day) {
            case 1:
            case 3:
            case 5:
                return "java";

            case 2:
            case 4:
                return "실습";

            case 6:
            case 7:
                return "휴식";

            default:
                return "잘못된 요일";
        }
    }

    public static void main(String[] args) {

        for (int i = 1; i <= 7; i++) {

            System.out.println(i + " : " + getSchedule(i));
        }

        System.out.println("0 : " + getSchedule(0));
        System.out.println("8 : " + getSchedule(8));
    }
}
