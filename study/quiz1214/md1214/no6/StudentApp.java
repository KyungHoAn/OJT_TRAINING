package quiz1214.md1214.no6;

public class StudentApp {
	public static void main(String[] args) {
		Student[] students = {
				new Student("민수", 80, 90),
				new Student("지영", 60, 70),
				new Student("현우", 90, 100)
		};

		int total = 0;

		for(int i = 0; i < students.length; i++) { // ==> length 가 헷갈림
			System.out.println(students[i].getName() + ": 총점" + students[i].getTotal()
			+ " 점 / 평균" + students[i].getAvg() + "점");
			total =total + students[i].getTotal();
		}
		double avg = (double) total / (students.length * 2);
		System.out.println("전체 편균 : " + avg);
		//System.out.printf("전체 편균 : %.1f " ,avg);  //==> %.1f 모르겠음
	}
}

