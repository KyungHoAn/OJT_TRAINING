package example.sample.test01;

/**
 * 숫자의 각 자릿수 합 구하기
 */
public class DigitSum {
    public static void main(String[] args) {
        String str = "5832";
        int sum = 0;
        for(int i=0; i<str.length(); i++) {
            sum += Integer.parseInt(str.substring(i, i+1));
        }
        System.out.println(sum);
    }
}
