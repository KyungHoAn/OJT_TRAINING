package jb01.pratice;

public class GpaResult {
    public static void main(String[] args) {
        int score = 90;

        if(score >= 90) {
            System.out.println("수");
        } else if (score >= 80) {
            System.out.println("우");
        } else if (score >= 70) {
            System.out.println("미");
        } else if (score >= 60) {
            System.out.println("양");
        } else {
            System.out.println("가");
        }
    }
}
