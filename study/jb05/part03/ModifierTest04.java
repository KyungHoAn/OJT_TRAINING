package jb05.part03;

/*
	FileName : ModifierTest04.java

	1. TopSecret02.class 가 중요한 class 라면 modifier 를 통해 상속할수 없도록 했으며,
		secretNo 를 readOnly로 명확히 함
	2. 또한 중요한 class 라면 객체 생성을 불가하게 한다.
		==> 아래의 coding 을 이해 하자. 생성자를 외부에서 접근하지 못하게 private 선언
		( <예> java.lang.System class 의 소스와 API를 통해 확인)
	3. static method 를 통해 instance 를 return 할 수 있도록 한다.
		==> 단,, 조건을 만족할 경우만 instance 를 return 함.
*/
final class TopSecret04{

    ///Field
    //==> access modifier 를 활용한 information hiding
    //==> final modifier 를 활용한 수정불가
    private final int secretNo = 7777;

    ///Constructor
    //==> Access modifier 를 통한 객체생성불가 (private Constructor 를 사용한 이유를 이해)
    private TopSecret04(){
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
    //==> managerNo 를 인자로 받아 instance 를 return 할 것인지를 판단한다.
    public static TopSecret04 getInstance(int managerNo){
        if(managerNo == 1234){
            return new TopSecret04();
        }else{
            return null;
        }
    }

}//end of class

public class ModifierTest04{

    ///main method
    public static void main(String[] args){

        TopSecret04 topSecret = TopSecret04.getInstance(1234);
        System.out.println(topSecret.getSecretNo(0));

        //==> ModifierTest01.class -> ModifierTest04.class 까지 변천하면서
        //==> Access Modifier 와 Modifier 의 사용, 활용 을 이해하자.

    }//end of main

}//end of class