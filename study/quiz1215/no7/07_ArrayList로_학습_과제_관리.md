# 문제 7. ArrayList로 학습 과제 관리

2026년 12월 15일 화요일 · 난이도: ★★★☆☆ (3/5)

학습 목표: 클래스 분리, 객체 컬렉션, 상태 변경

## 1. 문제 설명

과제별 완료 여부를 관리하시오. Task.java, TaskManager.java, TaskApp.java로 나눈다.

## 2. 테스트 데이터와 호출 순서

```java
TaskManager manager = new TaskManager();
manager.addTask(new Task(1, "반복문 복습"));
manager.addTask(new Task(2, "클래스 연습"));
manager.completeTask(1);
manager.completeTask(1);
manager.completeTask(99);
manager.printAll();
manager.printSummary();
```

## 3. 필수 구현 기능

과제 추가, 번호로 완료 처리, 전체 조회, 전체·완료·미완료 개수 조회를 구현한다.

## 4. 필수 구현 조건

- Task는 private 필드 id, title, completed를 가진다. 생성자는 id와 title을 받고 completed는 false로 시작한다.
- getter와 boolean complete()를 만든다. 이미 완료된 과제면 false를 반환한다.
- TaskManager는 private ArrayList<Task> tasks를 가진다.
- 번호 중복 추가는 거절하며, 없는 번호와 이미 완료된 번호는 구분하여 안내한다.
- TaskManager에 addTask, completeTask, printAll, printSummary를 작성한다.
- 번호는 양수, 제목은 비어 있지 않다고 가정한다.
- 실행 클래스는 `TaskApp`으로 작성한다.
- [공통 안내](../README.md)를 따른다. Scanner는 사용하지 않는다.

## 5. 실행 결과 예시

```text
1번 과제 완료
이미 완료한 과제입니다.
존재하지 않는 과제입니다.
1 / 반복문 복습 / 완료
2 / 클래스 연습 / 미완료
전체: 2개 / 완료: 1개 / 미완료: 1개
```

출력 문구와 공백은 달라도 되지만 값, 순서, 상태 변경 결과는 같아야 한다.

## 6. 단계별 힌트

번호는 리스트 인덱스가 아니다. 각 객체의 id를 비교해 찾는다. 추가 성공 메시지는 생략해도 된다.

## 7. 완료 확인

비어 있는 목록에서 현황 조회 시 세 개수가 모두 0인지, 중복 번호 추가 시 목록이 유지되는지 확인한다.
