package quiz1214.no6;

public class Student {
    private String name;
    private int ko;
    private int eng;

    public Student(String name , int ko , int eng){
        this.name = name;
        this.ko = ko;
        this.eng = eng;

    }

    public Student() {
    }

    public String getName() {
        return name;
    }

    public int getSumScore(){
        return ko + eng;
    }

    public double getAverage(){
        return (double) getSumScore() /2;
    }
}
