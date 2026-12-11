package example.sample.test03;

/**
 * 배열에서 두 번째로 큰 값 찾기
 */
public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = new int[]{12, 45, 7, 46, 30, 18};
        int secondLargest = 0;

        for(int i=0; i<arr.length; i++) {
            for(int j=i+1; j<arr.length; j++) {
                if(arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println(arr[1]);
    }
}
