# 문제 6. Vector로 최근 검색어 관리

2026년 12월 16일 수요일 · 난이도 ★★★☆☆ (3/5)

학습 목표: Vector, 문자열 비교, 순서 변경

## 1. 무엇을 만들까요

최근 검색어를 최대 3개까지 보관합니다. 최신 검색어가 맨 앞에 오고, 같은 검색어를 다시 검색하면 기존 항목을 지운 뒤 맨 앞으로 옮깁니다.

## 2. 먼저 만들 파일

패키지: `assignment.day1216.q06`. 아래 파일들은 모두 같은 패키지에 만듭니다.

| 파일 | 역할 |
| --- | --- |
| SearchHistory.java | 검색어 목록 관리 |
| SearchApp.java | 같은 객체에 검색 요청을 순서대로 호출 |

실행 파일은 `SearchApp.java`입니다. 여기에 `public static void main(String[] args)`를 작성하세요. 인터페이스 파일은 IntelliJ의 New → Java Class에서 Interface 종류를 선택해도 됩니다.

## 3. 구현할 메서드

아래 이름과 매개변수·반환 타입을 기준으로 작성하세요. 필요한 보조 메서드는 추가해도 됩니다. 메서드를 만들 때 반환형이 void인지, 계산값을 돌려주는지 먼저 확인하세요.

| 소속 | 메서드 또는 생성자 | 해야 할 일 |
| --- | --- | --- |
| SearchHistory | public void addKeyword(String keyword) | 기존 동일 검색어를 제거하고 앞에 추가합니다. 3개를 넘으면 맨 뒤를 삭제합니다. |
| SearchHistory | public void printAll() | 앞에서부터 번호와 검색어를 출력합니다. 비었으면 "검색 기록 없음"을 출력합니다. |
| SearchHistory | public void clear() | 전체 기록을 삭제합니다. |

## 4. main에서 실행할 순서

private Vector<String> keywords를 사용합니다. "자바", "배열", "클래스", "자바", "인터페이스" 순으로 추가한 뒤 조회, clear, 재조회합니다. null과 빈 검색어는 없다고 가정합니다.

Scanner와 입력 메뉴는 만들지 않습니다. 출력해야 할 반환값은 main에서 System.out.println으로 확인하세요.

## 5. 실행 결과 예시

```text
1. 인터페이스
2. 자바
3. 클래스
검색 기록 없음
```

출력 문구와 공백은 달라도 되지만 값, 순서와 상태는 같아야 합니다.

## 6. 구현 순서와 힌트

목록 생성과 조회부터 작성합니다. → 중복 없이 앞에 추가합니다. → 중복 이동을 구현합니다. → 최대 개수 제한을 연결합니다.

힌트: remove(keyword), add(0, keyword), size() 등을 사용할 수 있습니다. capacity()는 검색어 개수가 아닙니다.

## 7. 완료 확인

같은 검색어를 세 번 넣어도 1개만 남아야 합니다.

[공통 안내로 돌아가기](../README.md)
