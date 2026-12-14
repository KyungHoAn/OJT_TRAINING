package quiz1212.md1212.no5;

public class IdApp {
	public static void main(String[] args) {

		if (test("kim")) {
			System.out.println("kim : 사용 사용가능");
		}else{
			System.out.println("kim : 사용 불가능");
		}
		if(test("java")) {
			System.out.println("java : 사용 가능");
		}else {
			System.out.println("java : 사용 불가능");
		}
		if(test("student2026")){
			System.out.println("student2026 : 사용 가능");
		}else {
			System.out.println("student2026 : 사용 불가능");
		}
		if(test("abcdefghijklmn")){
			System.out.println("abcdefghijklmn : 사용 가능");
		}else {
			System.out.println("abcdefghijklmn : 사용 불가능");
		}
	}

	public static boolean test(String id){
		int length = id.length();

		if (length > 3 && length < 13 ){
			return true;
		}else {
			return false;
		}
	}
}
