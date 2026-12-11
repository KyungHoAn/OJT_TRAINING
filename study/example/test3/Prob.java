package example.test3;

public class Prob {
    public static void main(String[] args) {
        String sourceString = "everyday we have is one more than we deserve";
        String encodedString = "";

        // 프로그램을 구현부 시작
        // 참고 문자 'a'의 정수값은 97이며, 'z'는 122입니다.
        // char c = 'a';
        // int i=(int)c
        // char c1 = (char)1;

        for(int i=0; i<sourceString.length(); i++) {
            encodedString += (char)(sourceString.charAt(i)+3);
        }

        //프로그램구현부 끝
        System.out.println("암호화된 문자열 "+sourceString);
        System.out.println("암호화된 문자열 "+encodedString);
    }
}
