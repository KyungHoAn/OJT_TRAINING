package quiz1215.no5;

public class TextApp {
    public static void main(String[] args) {
        String text = "Java 2026!";

        int eng = 0;
        int num = 0;
        int space = 0;
        int etc = 0;

        for (int i = 0 ; i < text.length() ; i++){
            char ch = text.charAt(i);
            System.out.println(ch);

            if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z'){
                eng++;
            } else if (ch >= '0' && ch <='9') {
                num++;

            } else if (ch == ' ') {
                space++;

            }else
                etc++;
        }

        System.out.println("영문자 " + eng + " 개"  );
        System.out.println("숫자 " + num + " 개"  );
        System.out.println("공백 " + space + " 개"  );
        System.out.println("기타 " + etc + " 개"  );

    }
}