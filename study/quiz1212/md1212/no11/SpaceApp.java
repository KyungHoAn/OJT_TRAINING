package quiz1212.md1212.no11;

public class SpaceApp {

	public static void main(String[] args) {

		String text = " Java is fun";

		String result = removeSpaces(text);

		System.out.println("원본: [" + text + "]");
		System.out.println("결과: [" + result + "]");
	}

	public static String removeSpaces(String text) {

		String result = "";

		for (int i = 0; i < text.length(); i++) {

			char word = text.charAt(i);

			if (word != ' ') {

				result = result + word;
			}
		}

		return result;
	}
}
