package quiz1214.md1214.no1;

public class StudyTimeApp {
	public static void main(String[] args){
		int [] minutes = {40, 60, 30, 90, 0, 120, 80};
		int sum = 0;
		int total = 0;

		for(int i = 0; i < minutes.length; i++) {
			System.out.println(i + 1 + " 일차 : " + minutes[i] + "분");

			sum += minutes[i];

			if(minutes[i] >= 60) {
				total += 1;
			}
		}


		System.out.println("전체 : " + sum + "분");
		System.out.println("하루 평균 : " + (double) sum / 7 + "분");
		System.out.println("60분 이상 : " +  total + "일");
	}
}
