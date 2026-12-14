package quiz1212.no10;

public class TemperatureRecordApp {

    public static int findMaxIndex(int[] temperatures) {

        int maxIndex = 1;

        for (int i = 1; i < temperatures.length; i++) {

            if (temperatures[i] > temperatures[maxIndex]) {
                maxIndex = i;
            }

        }

        return maxIndex;
    }

    public static void main(String[] args) {

        int[] temperatures = {-3, 2, 5, 1, 5, -1, 60};

        int result = findMaxIndex(temperatures);

        System.out.println("최고 기온: " + temperatures[result] + "도");
        System.out.println("해당 일차: " + (result + 1) + "일차");
    }
}
