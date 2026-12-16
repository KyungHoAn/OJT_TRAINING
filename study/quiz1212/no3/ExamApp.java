package quiz1212.no3;

public class ExamApp {
    public static void main(String[] args){
        int a = 60;
        int b = 60;

        if (a>=40 && b>=40 && (a+b)/2>=60){
            System.out.println(a + "," + b + ": 합격입니다");
        }else {
            System.out.println(a + "," + b + ": 불합격입니다");
        }
    }
}
