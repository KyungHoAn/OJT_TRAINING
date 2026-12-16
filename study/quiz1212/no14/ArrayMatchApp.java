package quiz1212.no14;

public class ArrayMatchApp {
    public static void main(String[] args) {
        int[] first = {1, 2, 3};

        System.out.println("동일한 값과 순서 : " + isSame(first,new int[]{1,2,3}));
        System.out.println("다른 순서 : " + isSame(first,new int[]{1,3,2}));
        System.out.println("다른 길이 : " + isSame(new int[]{1,2},first));
        System.out.println("두 빈 배열 : " + isSame(new int[]{}, new int[]{}));
    }






    public static boolean isSame(int[] first, int[] second){
        if (first.length != second.length){
            return false;
        }

        for (int i = 0 ; i<first.length ; i++ ){
            if (first[i] != second[i]){
                return false;
            }
        }
        return true;
    }
}
