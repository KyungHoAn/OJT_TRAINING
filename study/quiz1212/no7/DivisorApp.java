package quiz1212.no7;

public class DivisorApp {

    public static int factor (int number) {

        int count = 0;

        System.out.print("약수: ");

        for (int i = 1; i <= number; i++) {

            if (number % i == 0) {

                System.out.print(i + " ");
                count++;

            }
        }

        System.out.println();

        return count;
    }

    public static void main(String[] args) {

        int result = factor (12);

        System.out.println("개수: " + result + "개");
    }
}
