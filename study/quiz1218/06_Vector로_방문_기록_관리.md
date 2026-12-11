# 문제 6. Vector로 방문 기록 관리

2026년 12월 18일 금요일 · 난이도 ★★★☆☆ (3/5)

학습 목표: Vector, 순회, 문자열 비교, 삭제

## 1. 무엇을 만들까요

장소 방문 기록을 순서대로 저장합니다. 같은 장소를 여러 번 방문할 수 있으며, 특정 장소의 방문 횟수와 기록 전체 삭제를 지원합니다.

## 2. 먼저 만들 파일

패키지: `assignment.day1218.q06`. 아래 파일들은 모두 같은 패키지에 만듭니다.

| 파일 | 역할 |
| --- | --- |
| VisitHistory.java | 기록 목록 |
| VisitApp.java | 테스트 호출 |

실행 파일은 `VisitApp.java`입니다. 여기에 `public static void main(String[] args)`를 작성하세요. 인터페이스 파일은 IntelliJ의 New → Java Class에서 Interface 종류를 선택해도 됩니다.

## 3. 구현할 메서드

아래 이름과 매개변수·반환 타입을 기준으로 작성하세요. 필요한 보조 메서드는 추가해도 됩니다. 메서드를 만들 때 반환형이 void인지, 계산값을 돌려주는지 먼저 확인하세요.

| 소속 | 메서드 또는 생성자 | 해야 할 일 |
| --- | --- | --- |
| VisitHistory | public void add(String place) | 기록을 맨 뒤에 추가합니다. |
| VisitHistory | public int count(String place) | 일치하는 기록 수를 반환합니다. |
| VisitHistory | public int removeAll(String place) | 해당 장소의 모든 기록을 삭제하고 삭제 개수를 반환합니다. |
| VisitHistory | public void printAll() | 번호와 장소를 출력합니다. 비었으면 "방문 기록 없음"을 출력합니다. |

## 4. main에서 실행할 순서

private Vector<String> places에 "도서관", "카페", "도서관", "공원", "도서관"을 순서대로 추가합니다. count("도서관") → removeAll("도서관") → printAll을 호출합니다. null과 빈 장소는 없습니다.

Scanner와 입력 메뉴는 만들지 않습니다. 출력해야 할 반환값은 main에서 System.out.println으로 확인하세요.

## 5. 실행 결과 예시

```text
도서관 방문: 3회
삭제 기록: 3개
1. 카페
2. 공원
```

출력 문구와 공백은 달라도 되지만 값, 순서와 상태는 같아야 합니다.

## 6. 구현 순서와 힌트

등록과 조회 → 횟수 세기 → 뒤에서부터 삭제 순으로 구현합니다.

힌트: 앞에서 삭제하면 원소가 당겨져 건너뛸 수 있습니다. 마지막 인덱스부터 감소시키며 검사하세요.

## 7. 완료 확인

같은 장소가 연속으로 저장된 경우도 전부 지워야 합니다. 없는 장소 삭제는 0입니다.

[공통 안내로 돌아가기](README.md)
