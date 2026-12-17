# 문제 6. Vector로 대기 명단 관리

2026년 12월 15일 화요일 · 난이도: ★★★☆☆ (3/5)

학습 목표: Vector, 객체, 추가·삭제·검색

## 1. 문제 설명

먼저 등록한 사람부터 호출하는 대기 명단을 만드시오. WaitingManager.java와 WaitingApp.java로 나눈다.

## 2. 테스트 데이터와 호출 순서

```java
WaitingManager manager = new WaitingManager();
manager.addName("민수");
manager.addName("지영");
manager.addName("민수");
manager.printAll();
manager.callNext();
manager.cancel("현우");
manager.cancel("지영");
manager.callNext();
```

## 3. 필수 구현 기능

이름 등록, 명단 출력, 첫 사람 호출 후 삭제, 이름으로 취소 기능을 구현한다.

## 4. 필수 구현 조건

- private Vector<String> names를 사용한다.
- addName(String name)은 중복 이름을 거절한다. 문자열은 equals 또는 contains로 비교한다.
- printAll()은 1번부터 번호를 붙인다.
- callNext()는 비어 있으면 안내하고, 아니면 첫 이름을 출력한 뒤 삭제한다.
- cancel(String name)은 없으면 안내하고 있으면 삭제한다.
- 입력 이름은 null이나 빈 문자열이 아니라고 가정한다. 각 처리 메서드는 void로 작성해도 된다.
- 실행 클래스는 `WaitingApp`으로 작성한다.
- [공통 안내](../README.md)를 따른다. Scanner는 사용하지 않는다.

## 5. 실행 결과 예시

```text
민수 등록 완료
지영 등록 완료
이미 등록된 이름입니다.
1. 민수
2. 지영
민수님 호출
등록되지 않은 이름입니다.
지영 취소 완료
대기자가 없습니다.
```

출력 문구와 공백은 달라도 되지만 값, 순서, 상태 변경 결과는 같아야 한다.

## 6. 단계별 힌트

개수는 size(), 첫 원소는 get(0), 삭제는 remove(0)으로 처리할 수 있다.

## 7. 완료 확인

한 명만 등록한 뒤 호출하면 명단이 비어야 한다. 취소 후 나머지 순서가 유지되는지 확인한다.
