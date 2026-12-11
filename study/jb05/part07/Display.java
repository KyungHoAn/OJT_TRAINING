package jb05.part07;

/*
	FileName : Display.java - 3
*/

/*
	<<< interface >>>
	o abstract method 집합 (기능만 정의한 class / pure abstract class )
	o 기능(method)만 정의 함 (구현 class 에서 O/R 강제)
	o 인스턴스 생성불가 (추상클래스와는 인스턴스 생성불가와 같은의미)
	o 실제적 사용은 SPEC 을 구현한 구현체(하위 객체)를 사용
*/
class BusCharge{
    ///Field
    String section;
    ///Constructor
    public BusCharge(){
    }
    public BusCharge(String section) {
        this.section=section;
    }
    ///method
    public void information() {
        System.out.println("버스요금표입니다.");
    }
}//end of class

//charge()를 선언한 interface
//==>기능의 정의(기능만 선언하여 정의한다면...) : 지하철,항공,역시 요금에도 사용가능.
interface Fee{
    public void charge();
}//end of class

//interface구현시 abstract method 필히 재정의(OverRiding)해야함 <==강제성
class Student extends BusCharge implements Fee{
    public Student(){
        super("학생");
    }
    /*
    //==> 이개의 Method 를 주석처리하고 컴파일을 보면, 컴파일 에러를 확인 하자.
    public void charge() {
        System.out.println("300원");
    }
    */
    public void charge() {
        System.out.println("300원");
    }
}//end of class

//interface구현시 abstract method 필히 재정의(OverRiding)해야함 <==강제성
class Adult extends BusCharge implements Fee{
    public Adult(){
        super("일반인");
    }
    public void charge() {
        System.out.println("500원");
    }
}//end of class

//interface구현시 abstract method 필히 재정의(OverRiding)해야함 <==강제성
class Old extends BusCharge implements Fee{
    public Old(){
        super("어르신");
    }
    public void charge() {
        System.out.println("공짜");
    }
}//end of class

public class Display{
    ///main method
    public static void main(String args[]){
        //<<구현 1>> 아래의 구현은 문제 없이 출력된다.
        Student bc1 = new Student();
        Adult bc2 = new Adult();
        Old bc3 = new Old();

        bc1.information();
        System.out.println(bc1.section);
        bc1.charge();

        bc2.information();
        System.out.println(bc2.section);
        bc2.charge();

        bc3.information();
        System.out.println(bc3.section);
        bc3.charge();

		/*
		<<구현 2>> 아래의 구현에서 문제 발생, 컴파일시 확인
		1. 하나 : 의도한 발생 이유
		2. 두울 : 문제를 해결과 출력이 될 수 있도록 구현 할수있는가?
		//==> 힌트 : CastingComplete.java 의 2번과정을 이해하자 / casting 연산자를 사용한 이유는??
		Fee [] fee = new Fee[3];
		fee[0] = new Student();
		fee[1] = new Adult();
		fee[2] = new Old();

		for(int i=0;i<fee.length;i++){
			fee[i].information();
			System.out.println(fee[i].section);
			fee[i].charge();
		}
		*/
    }//end of main
}//end of class