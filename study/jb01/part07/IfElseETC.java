package jb01.part07;

public class IfElseETC {
    ///main method
    public static void main(String args[]) {
        args = new String[]{"1", "2"};

        //==> \" 사용확인
        System.out.println("입력하신 \"1번째 인수\"는 : "+args[0]);
        System.out.println("입력하신 \"2번째 인수\"는 : "+args[1]);

        System.out.println("=========================================");

        //입력한 문자를 int DataType으로 변경 하는 Integer.parseInt() 사용
        int i = Integer.parseInt(args[0]);
        int j = Integer.parseInt(args[1]);

        //i,j 변수에 값을 확인하자.
        System.out.println("i="+i+"\t j="+j);	//<== 특수문자 \t 사용 : 출력결과확인
        System.out.println("한줄 처리\n");			//<== 특수문자 \n 사용 : 출력결과확인
        System.out.println("=========================================");

        if(i>j){
            System.out.println("i 가 j 보다 큽니다.");
        }else if(i==j){
            System.out.println("i 와 j 는 같습니다.");
        }else if(i<j){
            System.out.println("i 보다 j 가 큽니다.");
        }
    }//end of main

}//end of class