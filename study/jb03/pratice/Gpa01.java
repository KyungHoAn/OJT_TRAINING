package jb03.pratice;

/**
 * 학생의 점수를 입력받아 평균, 총점, 학점 출력하기
 */
public class Gpa01 {

    String name = "홍길동";
    int mathScore = 70;
    double englishScore = 82.6;
    int scienceScore = 97;

    public int sumScore() {
        return (int) (mathScore + englishScore + scienceScore);
    }

    public double avgScore() {
        return (mathScore + englishScore + scienceScore) / 3;
    }

    public String grade() {
        if (avgScore() >= 90) {
            return "A";
        } else if (avgScore() >= 80) {
            return "B";
        } else if (avgScore() >= 70) {
            return "C";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {
        System.out.println("실습 1. 학생의 점수를 입력받아 평균, 총점, 학점 출력하기.");

        System.out.println("======================");
        Gpa01 gpa01 = new Gpa01();
        System.out.println("======================");

        System.out.println("이름 : " + gpa01.name);
        System.out.println("평균 : " + gpa01.avgScore());
        System.out.println("총점 : " + gpa01.sumScore());
        System.out.println("학점 : " + gpa01.grade());
    }
}
