package quiz1217.no4;

public class AttendanceApp {

	// records	    출석 기록 배열
	// countPresent()	총 출석 일수 계산
	// longestStreak()	가장 긴 연속 출석 일수 계산
	// count	출석 횟수
	// current	현재 연속 출석 횟수
	// max	    가장 긴 연속 출석 횟수
	public static int countPresent(int[] records){
		int count = 0;

		for (int i = 0; i < records.length; i++){
			if(records[i] == 1){
				count++;
			}
		}
		return count;
	}

	public static int longestStreak(int[] records) {
		int current = 0;
		int max = 0;

		for (int i = 0; i < records.length; i++){
			if(records[i] == 1) {
				current++;
				if(current > max){
					max = current;
				}
			}else {
				current = 0;
			}
		}
		return max;
	}

	public static void main(String[] args) {
		int[] records = { 1, 1, 0, 1, 1, 1, 0, 1};

		System.out.println("총 출석: " + countPresent(records) + "일");
		System.out.println("최장 연속 출석: " + longestStreak(records) + "일");
	}
}
