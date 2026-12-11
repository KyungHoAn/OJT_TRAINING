# 문제 6. Vector로 재생 목록 편집

2026년 12월 17일 목요일 · 난이도 ★★★☆☆ (3/5)

학습 목표: Vector, 인덱스, 순서 교환

## 1. 무엇을 만들까요

곡 제목을 등록 순서대로 저장하고, 두 위치의 곡을 서로 교환합니다. 사용자에게 보이는 번호는 1부터 시작합니다.

## 2. 먼저 만들 파일

패키지: `assignment.day1217.q06`. 아래 파일들은 모두 같은 패키지에 만듭니다.

| 파일 | 역할 |
| --- | --- |
| Playlist.java | 곡 목록 관리 |
| PlaylistApp.java | 등록·교환·출력 |

실행 파일은 `PlaylistApp.java`입니다. 여기에 `public static void main(String[] args)`를 작성하세요. 인터페이스 파일은 IntelliJ의 New → Java Class에서 Interface 종류를 선택해도 됩니다.

## 3. 구현할 메서드

아래 이름과 매개변수·반환 타입을 기준으로 작성하세요. 필요한 보조 메서드는 추가해도 됩니다. 메서드를 만들 때 반환형이 void인지, 계산값을 돌려주는지 먼저 확인하세요.

| 소속 | 메서드 또는 생성자 | 해야 할 일 |
| --- | --- | --- |
| Playlist | public void addSong(String title) | 제목을 맨 뒤에 추가합니다. 같은 제목도 허용합니다. |
| Playlist | public boolean swap(int first, int second) | 두 번호가 모두 유효하면 곡을 교환하고 true, 아니면 false를 반환합니다. 같은 번호는 true이며 그대로 둡니다. |
| Playlist | public void printAll() | 번호와 제목을 출력합니다. 비어 있으면 "재생 목록 없음"을 출력합니다. |

## 4. main에서 실행할 순서

private Vector<String> songs를 사용합니다. "봄", "여름", "가을" 추가 → swap(1,3)의 반환값 출력 → printAll → swap(0,2)의 반환값 출력. null과 빈 제목은 전달하지 않습니다.

Scanner와 입력 메뉴는 만들지 않습니다. 출력해야 할 반환값은 main에서 System.out.println으로 확인하세요.

## 5. 실행 결과 예시

```text
교환: true
1. 가을
2. 여름
3. 봄
잘못된 교환: false
```

출력 문구와 공백은 달라도 되지만 값, 순서와 상태는 같아야 합니다.

## 6. 구현 순서와 힌트

추가와 조회 → 번호 검사 → 인덱스 변환 → 임시 변수로 교환 순으로 구현합니다.

힌트: 먼저 두 번호가 1~size() 범위인지 확인한 뒤 각각 1을 빼세요. get과 set을 사용합니다.

## 7. 완료 확인

잘못된 교환 뒤 목록이 그대로인지 확인합니다. 빈 목록에서 swap(1,1)은 false입니다.

[공통 안내로 돌아가기](README.md)
