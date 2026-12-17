package quiz1214.md1214.no6;

public class Student {
	private String name;
	private int korean;
	private int english;

	public Student(String name, int korean, int english) {
		this.name = name;
		this.korean = korean;
		this.english = english;
	}

	public String getName() {
		return name;
	}

	public int getTotal(){
		return korean + english;
	}

	public int getAvg() {
		return getTotal() / 2;
	}
}
