package quiz1214.no3;

public class ScoreAdjustApp {


    public static void printScores(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + " ");
        }
        System.out.println();
    }

    public static void adjustScores(int[] scores, int bonus) {
        for (int i = 0; i < scores.length; i++) {

            scores[i] +=  bonus;

            if (scores[i] > 100) {
                scores[i] = 100;
            }
        }
    }

    public static void main(String[] args) {

        int[] scores = {55, 78, 98, 40, 100};
        int bonus = 5;

        System.out.print("보정 전: ");
        printScores(scores);

        adjustScores(scores, bonus);

        System.out.print("보정 후: ");
        printScores(scores);

        int count = 0;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= 60) {
                count++;
            }
        }

        System.out.println("60점 이상 : " + count + "명");
    }
}

