# kotlin-lotto-precourse

## 테스트 실행
```text
.\gradlew.bat clean test
```

## 과제 진행 요구 사항
- [로또](https://github.com/woowacourse-precourse/kotlin-lotto-8) 저장소를 포크하고 클론으로 시작
- 기능 구현 전 `README.md`에 정리한 기능 목록 단위 추가
- [AngularJS Git Commit Message Conventions](https://gist.github.com/stephenparish/9941e89d80e2bc58a153)을 참고하여 커밋 메시지 작성
  ```text
  <type>(<scope>): <subject>
  <BLANK LINE>
  <body>
  <BLANK LINE>
  <footer>
  ```
    - Allowed `<type>`
        - feat
        - fix
        - docs
        - style
        - refactor
        - test
        - chore
    - Allowed `<scope>`
        - 커밋 변경 범위
        - EX) \$location, \$browser, \$compile, $rootScope, ngHref, ngClick, ngView
    - `<subject>` text
        - 현재 시제 사용한 변경 사항 작성 (과거형, 미래형 금지)
        - 첫 글자 대문자 사용 금지
        - 끝에 점(.) 작성 X
    - Message body
        - 변화에 대한 동기 등 작성
        - 여기서도 과거형, 미래형 금지
    - Message Footer
        - 모든 호환이 깨지는 변경 사항 명시
        - 변경 내용의 설명
        - 변경의 이유
        - 이전 코드에서 새 버전으로 옮길 때 필요한 안내

## 기능 요구 사항
> 간단한 로또 발매기를 구현

- 로또 번호의 숫자 범위는 `1 ~ 45`까지
- 1개의 로또를 발행할 때 중복되지 않는 6개의 숫자를 뽑음
- 당첨 번호 추첨 시 중복되지 않는 숫자 6개와 보너스 번호 1개를 뽑음
- 당첨은 1등부터 5등까지 있으며, 당첨 기준과 금액은 아래와 같음
  - 1등 : 6개 번호 일치 / 2,000,000,000원
  - 2등 : 5개 번호 + 보너스 번호 일치 / 30,000,000원
  - 3등 : 5개 번호 일치 / 1,500,000원
  - 4등 : 4개 번호 일치 / 50,000원
  - 5등 : 3개 번호 일치 / 5,000원
- 로또 구입 금액을 입력하면 구입 금액에 해당하는 만큼 로또 발행해야함
- 로또 1장의 가격은 1,000원
- 당첨 번호와 보너스 번호를 입력받음
- 사용자가 구매한 로또 번호와 당첨 번호를 비교하여 당첨 내역 및 수익률 출력 후 로또 게임 종료
- 사용자가 잘못된 값 입력 시 `IllegalArgumentException`을 발생시키고, '[ERROR]'로 시작하는 메시지 출력
  - 그리고 그 부분부터 다시 입력 받음
  - `Exception`이 아닌 `IllegalArgumentException`, `IllegalStateException`등 명확한 유형 처리

## 입출력 요구 사항
### 입력
- 로또 구입 금액을 입력 받음. 1,000원 단위로 입력 받으며, 나누어 떨어지지 않으면 예외 처리
```text
14000
```
- 당첨 번호를 입력 받음. 번호는 `,`를 기준으로 구분
```text
1,2,3,4,5,6
```
- 보너스 번호를 입력 받음
```text
7
```

### 출력
- 발행한 로또 수량 및 번호를 출력. 로또 번호는 오름차순으로 정렬하여 보여줌
```text
8개를 구매했습니다.
[8, 21, 23, 41, 42, 43] 
[3, 5, 11, 16, 32, 38] 
[7, 11, 16, 35, 36, 44] 
[1, 8, 11, 31, 41, 42] 
[13, 14, 16, 38, 42, 45] 
[7, 11, 30, 40, 42, 43] 
[2, 13, 22, 32, 38, 45] 
[1, 3, 5, 14, 22, 45]
```
- 당첨 내역을 출력
```text
3개 일치 (5,000원) - 1개
4개 일치 (50,000원) - 0개
5개 일치 (1,500,000원) - 0개
5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
6개 일치 (2,000,000,000원) - 0개
```

- 수익률은 소수점 둘째 자리에서 반올림 (ex. `100.0%`, `51.5%`, `1,000,000.0%`)
```text
총 수익률은 62.5%입니다.
```

- 예외 사항황 시 에러 문구를 출력해야 한다. 단, 에러 문구는 `[ERROR]`로 시작해야함
```text
[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.
```

### 실행 결과 예시
```text
구입금액을 입력해 주세요.
8000

8개를 구매했습니다.
[8, 21, 23, 41, 42, 43] 
[3, 5, 11, 16, 32, 38] 
[7, 11, 16, 35, 36, 44] 
[1, 8, 11, 31, 41, 42] 
[13, 14, 16, 38, 42, 45] 
[7, 11, 30, 40, 42, 43] 
[2, 13, 22, 32, 38, 45] 
[1, 3, 5, 14, 22, 45]

당첨 번호를 입력해 주세요.
1,2,3,4,5,6

보너스 번호를 입력해 주세요.
7

당첨 통계
---
3개 일치 (5,000원) - 1개
4개 일치 (50,000원) - 0개
5개 일치 (1,500,000원) - 0개
5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
6개 일치 (2,000,000,000원) - 0개
총 수익률은 62.5%입니다.
```

## 프로그래밍 요구 사항 1
- 실행 환경 : Kotlin 2.2.0
- Kotlin 코드로만 구현
- 프로그램 실행의 시작점은 Application의 main()
- 변경 금지
    - build.gradle.kts
- 요구 사항에 달리 명시하지 않는 한 파일, 패키지 등 이름 변경 또는 이동 금지
- 외부 라이브러리 사용 금지
- 프로그램 종료 시 호출 금지
    - System.exit()
    - exitProcess()
- 코드 컨벤션 준수 : [Kotlin Style Guide](https://kotlinlang.org/docs/coding-conventions.html)

## 프로그래밍 요구 사항 2
- indent(인덴트, 들여쓰기) depth를 3이 넘지 않도록 구현 (2까지만 허용)
    - EX) while문 안에 if문이 있으면 indent는 2
- 함수가 한 가지 일만 하도록 최대한 작게 작성
- JUnit와 AssertJ를 이용하여 정리한 기능 목록이 정상적으로 작동하는 지 테스트 코드 확인
    - 테스트 도구는 아래 문서를 참고하여 학습
        - [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide)
        - [AssertJ User Guide](https://assertj.github.io/doc)
        - [AssertJ Exception Assertions](https://www.baeldung.com/assertj-exception-assertion)
        - [Guide to JUnit 5 Parameterized Tests](https://www.baeldung.com/parameterized-tests-junit-5)

## 프로그래밍 요구 사항 3
- 함수의 길이가 15라인을 넘어가지 않도록 구현
  - 함수가 한 가지 일만 하도록 구현
- else를 지양
  - 금지가 아닌 지양인 이유는 상황에 따라 오히려 더 깔끔해 보일 수 있음
  - return 방식으로 구현하는 것을 생각해볼 것
- Enum 클래스를 적용하여 프로그램을 구현
- 구현한 기능에 대한 단위 테스트를 작성. 단 UI 로직은 제외

## 라이브러리
- `camp.nextstep.edu.missionutils`에서 제공하는 `Randoms`및 `Console` API를 사용하여 구현
  - Random 값 추출은 `camp.nextstep.edu.missionutils.Randoms`의 `pickUniqueNumbersInRange()`
  - 사용자 입력 값은 `camp.nextstep.edu.missiontuils.Console`의 `readLine()`을 활용

### 사용 예시
- 1 ~ 45 사이의 중복되지 않은 정수 6개 반환
```text
Randoms.pickUniqueNumbersInRange(1, 45, 6)
```

## Lotto 클래스
- 제공된 `Lotto` 클래스를 사용하여 구현
- `Lotto`에 numbers 이외의 필드(인스턴스 변수)를 추가할 수 없음
- `numbers`의 접근 제어자인 `private` 변경 금지
- `Lotto`의 패키지를 변경할 수 있음
```text
package lotto

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
    }

    // TODO: 추가 기능 구현
}
```