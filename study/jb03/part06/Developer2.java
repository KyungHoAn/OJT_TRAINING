package jb03.part06;

/*
 * FileName : Developer2.java
 *
 * ::강사의 활동과, 개발을 병행하는 홍길동을 Object Modeling
 * 1.출결동의 명사화 가능한 것 : attribute ==> Field
 * 2.행위에 해당하는 사항 : behavior ==> Method
 * 3.참여한 project 의 name 을 표기 할 수 있는 행위 추가
 * 4.강의 수에 따른 income 의 정도를 명시 할 수 있는 행위 추가
 *
 * ::추가적인 사항
 * 1. Field 정보를 return 하는 행위를 한 getter method 정의
 * ( 객체의 attribute 는 information hiding(Encapsulation)되어 있으며,
 * 행위를 통해서 information hiding 되어 있는 정보에 접근할 수 있다 )
 *
 * OOP 의 information hiding 즉 정보은닉의 개념에서 getter method 의 의미를 확인
 * ==> 추후 information hiding 지원하는 access Modifier 다시 정리 합니다.
 */
public class Developer2 {

    ///Field==>특성, 속성(attribute) 표현
    //private String name = "홍길동";
    String name = "홍길동";
    String job = "개발자";
    int avgIncome = 100;
    int projectCareer; // <== Field 선언만 한 경우(변수선언만 한경우) 초기화 유무는?

    ///Method==>기능, 행위(behavior) 표현
    /*
     * project 에 참여하여 수입의 증가 및 경력을 쌓음을 나타내는 method
     * 1. income 을 1 증가
     * 2. projectCareer 를 1증가
     * 행위
     */
    public void participateProject() {
        System.out.println("프로그램개발로 수입증가, 경력쌓음");
        avgIncome++;
        projectCareer++;
    }

    /*=========== 추가된 method(OverLoading Method) ===========
     * project 에 참여하여 수입의 증가 및 경력을 쌓음을 나타내는 method
     * 1. income 을 1 증가
     * 2. projectCareer 를 1증가
     * :: 위의 두 행위 외 project 의 name 을 디스플레이하는 행위
     */
    public void participateProject(String project) {
        System.out.println(project + ">> project 참여로 수입증가, 경력쌓음");
        avgIncome++;
        projectCareer++;
    }

    /*
     * 강의를 통해 수입의 증가
     * 1. income 을 1 증가
     * 행위
     */
    public void instruct() {
        System.out.println("강의를 통한 수입증가");
        avgIncome++;
    }

    /*=========== 추가된 method(OverLoading Method) ===========
     * 강의를 통해 수입의 증가
     * 1. 강의의 수에 따라 income 을 증가
     * 행위
     */
    public void instruct(int lectureCount) {
        System.out.println(lectureCount + "개 강의 를 통한 수입증가");
        avgIncome += lectureCount;
    }

    ///////////////////// 추가된 부분 /////////////////////////////
    /*
     * 상태값을 return 하는 행위(getter method)를 정의.
     * ==> 객체의 모든 정보는 Encapsulation 되어 있으며,
     * ==> 행위를 통해 Encapsulation 되어있는 상태값에 접근할 수 있다.
     */
    public String getName() {
        System.out.println("getName() method");
        return name;
    }

    public String getJob() {
        System.out.println("getJob() method");
        return job;
    }

    public int getAvgIncome() {
        System.out.println("getAvgIncome() method");
        return avgIncome;
    }

    public int getProjectCareer() {
        System.out.println("getProjectCareer() method");
        return projectCareer;
    }

} //end of class