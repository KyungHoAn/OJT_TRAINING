package jb01.part05;

public class CastingTest {

    // main 메서드
    public static void main(String[] args) {

        byte b1 = 100;
        byte b2 = 20;

        // byte끼리 연산하면 결과가 int로 승격되므로 byte 변수에 바로 담으면 컴파일 오류가 발생함
        // byte b3 = b1 + b2;

        // 명시적 형변환으로 byte에 담는 예시
        byte b4 = (byte) (b1 + b2);
        System.out.println("b4(b1+b2) : " + b4);

        // 100 + 120 = 220 이지만 byte 범위(-128~127)를 넘어가 오버플로우가 발생함
        byte b5 = (byte) (b1 + b4);
        System.out.println("b5(b1+b4) : " + b5); // -36

        // 묵시적 형변환(int 변수로 받기)
        int i1 = b1 + b2;
        System.out.println(i1);
        int i2 = b1 + b4;
        System.out.println(i2);

        // 서로 다른 타입 연산 시 더 넓은 범위(double)로 자동 승격
        double test01 = 100 + 0.5;
        System.out.println(test01);

        // 실수 연산 결과를 정수형에 바로 대입하면 컴파일 오류가 발생함
        // int test02 = 100 + 0.5;

        // 정수 나눗셈(201 / 2)은 소수점 이하를 버린 정수 100이 됨
        int i3 = 201 / 2;
        System.out.println("i3(201/2) : " + i3);

        // 정수 나눗셈 결과(100)를 double에 대입하면 100.0으로 표현됨
        double d1 = 201 / 2;
        System.out.println("d1(201/2) : " + d1);

        // 한쪽을 double로 캐스팅해 실수 나눗셈을 수행하면 100.5가 됨
        double d2 = (double) 201 / 2;
        System.out.println("d2(201/2) : " + d2);

    } // end of main

} // end of class