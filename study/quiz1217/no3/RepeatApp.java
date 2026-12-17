package quiz1217.no3;

public class RepeatApp {

	// word  반복할 단어
	// count 반복 횟수
	// separator 단어 사이에 넣을 구분자,
	// result 완성된 문자열을 저장할 변수
	// repeat 반복
	public static String repeat(String word, int count, String separator){
    	if(count <= 0){
			return "";
		}
		String result = "";

		for (int i = 0; i < count; i++){
			if (i > 0) {
				result += separator;
			}
			result += word;
		}
		return result;
	}

	public static void main(String[] args) {
		System.out.println(repeat("Java", 3, "-"));
		System.out.println(repeat("Hi", 1, ","));
		System.out.println("[" + repeat("A", 0, "/") + "]");
	}
}
