public class Test1 {
    public static void main(String[] args) {

        int num = 71;

        int a = num % 2;

        int b = num % 3;

        if(a==0 && b == 0) {
            System.out.println("짝수이거나 3의 배수입니다.");
        } else if(a==1 && b == 0) {
            System.out.println("홀수이거나 3의 배수입니다.");
        } else if(a==0) {
            System.out.println("짝수");
        } else if(a==1) {
            System.out.println("홀수");
        }
    }
}
