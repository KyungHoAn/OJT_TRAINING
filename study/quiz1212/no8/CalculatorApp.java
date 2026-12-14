package quiz1212.no8;

public class CalculatorApp {

    int left;
    int right;
    char operator;


    public CalculatorApp(int left, int right, char operator) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }


    public int calculate() {

        switch (operator) {

            case '+':
                return left + right;

            case '-':
                return left - right;

            case '*':
                return left * right;

            default:
                return 0;
        }
    }

    public static void main(String[] args) {

        CalculatorApp cal1 = new CalculatorApp(7, 3, '+');
        CalculatorApp cal2 = new CalculatorApp(7, 3, '-');
        CalculatorApp cal3 = new CalculatorApp(7, 3, '*');
        CalculatorApp cal4 = new CalculatorApp(7, 3, '?');

        System.out.println("덧셈: " + cal1.calculate());
        System.out.println("뺄셈: " + cal2.calculate());
        System.out.println("곱셈: " + cal3.calculate());
        System.out.println("미지원 연산: " + cal4.calculate());
    }
}
