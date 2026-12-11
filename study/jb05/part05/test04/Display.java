package jb05.part05.test04;

/*
	FileName : Display.java - 2
	1. BusCharge class 의 charge() Method 사용유무는..?
	2. 하위 클래스(Student,Adult,Old)에서 charge() Method 가 OverRiding 않는다면..?
*/

/*
	==> abstract Method / abstract class 의 필요성 이해
	o abstract Method
		구체적 내용이 없는 Method
		하위 클래스에서 구체적으로 재정의(OverRiding)해야하는 강제성을 갖는 Method
	o abstract class
		구체적이지 않은 abstract Method 가 정의된 클래스
		일반화적 관계, 공통적,일반적인 행위와 속성을 공유를 목적으로 정의된 클래스
		==> abstract class 는 instance 생성 할 수 없다.. 중요..중요 <<<<
*/
abstract class BusCharge{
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
    /*
    //==> 사용하는지 않으며, 하위클래스에 OverRiding을 강제하는 추상메소드적용
    public void charge(){
        System.out.println("학생:300,일반:500,어르신:공짜");
    }
    */
    public abstract void charge();
}//end of class

//abstract class 상속시 abstract method 반드시 재정의(OverRiding)해야함 <==강제성
class Student extends BusCharge{
    public Student(){
        super("학생");
    }
    public void charge() {
        System.out.println("300원");
    }
}//end of class

//abstract class 상속시 abstract method 반드시 재정의(OverRiding)해야함 <==강제성
class Adult extends BusCharge{
    public Adult(){
        super("일반인");
    }
    public void charge() {
        System.out.println("500원");
    }
}//end of class

//abstract class 상속시 abstract method 반드시 재정의(OverRiding)해야함 <==강제성
class Old extends BusCharge{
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
        //==> 객체생성과정과 타입선언의 관계 (상위 타입으로 하위 인스턴스 참조 -> is-a Relation)
        //Abstract class 는 객체 생성불가 그나마 type 선언은 ????
        BusCharge bc1 = new Student();		//Student s1 = new Student();
        BusCharge bc2 = new Adult();		//Adult a1 = new Adult();
        BusCharge bc3 = new Old();			//Old o1 = new Old();
        //==> Polymorphism : 하나의 인터페이스로 접근 및 다양한 활용

        bc1.information();
        System.out.println(bc1.section);
        bc1.charge();

        bc2.information();
        System.out.println(bc2.section);
        bc2.charge();

        bc3.information();
        System.out.println(bc3.section);
        bc3.charge();

        //==> 위의 코딩과 아래의 코딩을 비교하면....
        //==> 1. 전역 부분은 없는가!
        //==> 2. 같은 Data Type 묶음 (배열 : Array)을 이용하여 일괄적으로 관리 할 수는 없는가?
        BusCharge[] bc = new BusCharge[3];
        bc[0] = new Student();
        bc[1] = new Adult();
        bc[2] = new Old();

        for(int i=0;i<bc.length;i++){
            bc[i].information();
            System.out.println(bc[i].section);
            bc[i].charge();
        }

    }//end of main
}//end of class