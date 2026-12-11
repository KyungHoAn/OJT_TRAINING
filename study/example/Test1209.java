package example;

public class Test1209 {

    public Test1209() {}
    public static void main(String[] args) {
        int[] arr = new int[10];

        // arr[0] = 1
        // arr[1] = 2

        int[] arr2 = new int[10];

        for(int i=0;i<arr.length;i++) {
            arr[i] = i+1;
//            System.out.println((i+1)+ "번째" + arr[i]);
        }


        // 2 step

        // arr2[0] = arr[0]
        // arr2[1] = arr[1]

        if(arr.length == arr2.length) {
            for(int i=0; i<arr2.length; i++) {
                arr2[i] = arr[i];
            }
        }
    }
}
