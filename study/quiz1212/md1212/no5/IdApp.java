package quiz1212.md1212.no5;

public class IdApp {
	public static void main(String[] args) {
		id("kim");
		id("java");
		id("student2026");
		id("abcdefghijklmn");
	}

	public static boolean isValidId(String id) {
		int length = id.length();

		if(length > 3 && length < 13) {
			return true;
		}else {
			return false;
		}
	}

	public static void id(String id) {
		if(isValidId(id)){
			System.out.println(id + ": 사용 가능");
		}else {
			System.out.println(id + ": 사용 불가능");
		}
	}
}

