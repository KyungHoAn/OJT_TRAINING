package quiz1214.md1214.no3;

public class ScoreAdjustApp {
	public void printScores(int[] scores){
		for(int i = 0; i < scores.length; i++){
			System.out.print(scores[i] + " ");
		}
	}

	public void adjustScores(int[] scores, int bons){
		for(int i = 0; i < scores.length; i++){
			scores[i] += scores[i] + bons;

			if(scores[i] > 100){
				scores[i] = 100;
			}
		}
	}

	public static void main(String[] args) {
		int[] scores = {55, 78, 98, 40, 100};
		int bonus = 5;

		ScoreAdjustApp app = new ScoreAdjustApp();

		System.out.print("보정 전: ");
		app.printScores(scores);

		app.adjustScores(scores, bonus);

		System.out.print("보정 후: ");
		app.printScores(scores);

		int count = 0;

		for (int i = 0; i < scores.length; i++) {
			if (scores[i] >= 60) {
				count++;
			}
		}

		System.out.print("60점 이상: " + count + "명");
	}
}