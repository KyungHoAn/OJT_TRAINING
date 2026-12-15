package quiz1214.no6;

public class StudentApp {
    public static void main(String[] args){
        Student[] students = {
                new Student("민수", 80, 90),
                new Student("지영", 60, 70),
                new Student("현우", 90, 100)
        };

        int Sum = 0;

        for (int i = 0; i < students.length; i++) {
            System.out.println(
                    students[i].getName() + ": 총점 " + students[i].getSumScore() + "점 / 평균 " +(students[i].getAverage()) + "점"
            );

            Sum += students[i].getSumScore();
        }

        double totalAverage = (double) Sum / (students.length * 2);

        System.out.printf("전체 평균: %.1f" , totalAverage);  //소수점 반옹임 하는 식 찾아서 작성 (%.1f,) ---> 원래 작성 했던 코드는  System.out.printf("전체 평균: " +  totalAverage);





    }
}
