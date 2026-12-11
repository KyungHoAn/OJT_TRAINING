package jb05.part03;

/*
	FileName : ModifierTest03.java

	1. TopSecret02.class 가 중요한 class 라면 modifier 를 통해 상속할수 없도록 했으며,
		secretNo 를 readOnly로 명확히 함
	2. 또한 중요한 class 라면 객체 생성을 불가하게 한다.
		==> 아래의 coding 을 이해 하자. 생성자를 외부에서 접근하지 못하게 private 선언
		( <예> java.lang.System class 의 소스와 API를 통해 확인)
	3. static method 를 통해 instance 를 return 할 수 있도록 한다.
*/
final class TopSecret03{

    ///Field
    //==> access modifier 를 활용한 information hiding
    //==> final modifier 를 활용한 수정불가
    private final int secretNo = 7777;

    ///Constructor
    //==> Access modifier 를 통한 객체생성불가 (private Constructor 를 사용한 이유를 이해)
    private TopSecret03(){
    }

    ///Method
    //getter Method
    //==> method 를 통해 조건을 충족할 경우만 secretNo를 return
    public int getSecretNo(int pwd){
        if(pwd == 0){
            return secretNo;
        }else{
            return 0;
        }
    }

    //static method 를 이용한 instance return 정의하여 다른 class 에서 사용가능.
    public static TopSecret03 getInstance(){
        TopSecret03 topSecret = new TopSecret03();
        return topSecret;
        //return new TopSecret03();
    }

}//end of class

public class ModifierTest03{

    ///main method
    public static void main(String[] args){

        //생성자가 private 로 instance 생성(생성자 호출) 불가눙
//        TopSecret03 topSecret = new TopSecret03();

        //instance 생성을 막고, static method 를 통해 객체를 return 받는다.
        TopSecret03 topSecret = TopSecret03.getInstance();
        System.out.println(topSecret.getSecretNo(0));

    }//end of main

}//end of class