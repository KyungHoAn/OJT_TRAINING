package quiz1215.no5;

public class TextApp {
	public static void main(String[] args){

		String text = "Java 2026!";

		int en = 0; // 대문자
		int eng = 0; // 소문자
		int num = 0; // 숫자
		int space = 0; // 공백
		int etc = 0; // 기타

		for(int i = 0; i < text.length(); i++) {
			char ch = text.charAt(i);
			System.out.println(ch);

			if(ch >= 'A' && ch <= 'Z' ){
				en++;
			}else if (ch >= 'a' && ch <= 'z'){
				eng++;
			}else if (ch >= '0' && ch <= '9'){
				num++;
			} else if (ch == ' ') {
				space++;
			}else {
				etc++;
			}
		}

		System.out.println("영문자 (대문자) : "+ en + "개");
		System.out.println("영문자 (대문자) : "+ eng + "개");
		System.out.println("숫자 : "+ num + "개");
		System.out.println("공백 : "+ space + "개");
		System.out.println("기타 : "+ etc + "개");
	}
}
