package quiz1215.no6;

import java.util.Vector;

public class WaitingManager {

	private Vector<String> names = new Vector<>();

	public void addName(String name) {
		if (names.contains(name)) {
			System.out.println("이미 등록된 이름입니다.");
		} else {
			names.add(name);
			System.out.println(name + " 등록 완료");
		}
	}

	public void printAll() {
		for (int i = 0; i < names.size(); i++) {
			System.out.println((i + 1) + ". " + names.get(i));
		}
	}

	public void callNext() {
		if (names.isEmpty()) {
			System.out.println("대기자가 없습니다.");
		} else {
			System.out.println(names.get(0) + "님 호출");
			names.remove(0);
		}
	}

	public void cancel(String name) {
		if (names.contains(name)) {
			names.remove(name);
			System.out.println(name + " 취소 완료");
		} else {
			System.out.println("등록되지 않은 이름입니다.");
		}
	}
}