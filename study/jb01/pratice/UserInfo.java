package jb01.pratice;

/**
 * 이름과 전화번호를 입력하고 출력하는 예제
 */
public class UserInfo {
    public static void main(String[] args) {
        args = new String[]{"홍길동", "011-1111-1111"};

        System.out.println("나의 이름은 \""+ args[0] + "\"입니다.");
        System.out.println("\""+args[0]+"\"씨의 [hp]는 \""+args[1]+"\"입니다.");
    }
}
