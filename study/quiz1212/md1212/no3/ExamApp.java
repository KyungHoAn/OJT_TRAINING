package quiz1212.md1212.no3;

public class ExamApp {
	public static boolean isPassed(int first, int second) {

		double avg = (first + second) / 2.0;

		if (first >= 40 && second >= 40 && avg >= 60){
			return true;
		}else {
			return false;
		}
	}

	public static void main(String[] args){

		if(isPassed(80, 50)) {
			System.out.println("80, 50 : 합격");
		}else {
			System.out.println("80, 50 : 불합격");
		}if(isPassed(100, 30)) {
			System.out.println("100, 30 : 합격");
		}else {
			System.out.println("80, 50 : 불합격");
		}if(isPassed(50, 50)) {
			System.out.println("50, 50 : 합격");
		}else {
			System.out.println("80, 50 : 불합격");
		}if(isPassed(60, 60)) {
			System.out.println("60, 60 : 합격");
		}else {
			System.out.println("60, 60 : 불합격");
		}
	}
}
