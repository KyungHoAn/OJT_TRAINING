package example.sample.test04;

/**
 * 배열의 숫자별 등장 횟수 구하기
 */
public class NumberCounter {
    public static void main(String[] args) {
        int[] arr = {3,1,3,2,1,3,4};
        int[] count = new int[10];

        for (int i=0; i<arr.length; i++) {
            count[arr[i]]++;
            System.out.println(arr[i] + " : " + count[arr[i]]);
        }
    }
}
