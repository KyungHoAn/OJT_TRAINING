package quiz1215.no6;

public class WaitingApp {
	public static void main(String[] args) {

		WaitingManager manager = new WaitingManager();

		manager.addName("민수");
		manager.addName("지영");
		manager.addName("민수");
		manager.printAll();
		manager.callNext();
		manager.cancel("현우");
		manager.cancel("지영");
		manager.callNext();
	}
}