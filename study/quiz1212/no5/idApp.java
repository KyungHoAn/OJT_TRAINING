package quiz1212.no5;

public class idApp {

    public static boolean isValidId(String id) {

        int length = id.length();

        if (length >= 4 && length <= 12) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void main(String[] args) {

        System.out.println("kim: " + (isValidId("kim") ? "사용가능" : "사용불가"));

        System.out.println("java: " + (isValidId("java") ? "사용 가능" : "사용 불가"));

        System.out.println("student2026: " + (isValidId("student2026") ? "사용 가능" : "사용 불가"));

        System.out.println("abcdefghijklmn: " + (isValidId("abcdefghijklmn") ? "사용 가능" : "사용 불가"));
    }
}