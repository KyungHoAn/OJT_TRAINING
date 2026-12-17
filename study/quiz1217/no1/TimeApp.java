package quiz1217.no1;

public class TimeApp {
    public static String fomatTime(int totalseconds) {
		// 시간 계산
		int hours = totalseconds / 3600;
		int remaining = totalseconds % 3600;
		int minutes = remaining / 60;
		int seconds = remaining % 60;

		return hours + "시간" + minutes + " 분 " + seconds + " 초";
	}

	public static void main(String[] args) {
		System.out.println(fomatTime(0));
		System.out.println(fomatTime(59));
		System.out.println(fomatTime(60));
		System.out.println(fomatTime(3661));
	}
}
