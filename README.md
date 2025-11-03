# kotlin-lotto-precourse

[1. 입력 기능](#입력-기능)

[2. 출력 기능](#출력-기능)

[3. Model](#model)

[4. View](#view)

[5. Controller](#controller)

## 기능 요구 사항

간단한 로또 발매기 구현

### 입력 기능

구입 금액 입력 기능

- [ ] 1,000원 단위 기준으로 로또 구입 금액을 입력 받는다.
    - 유효성 검사
    - [ ] 입력 금액이 양의 정수가 아니면 `IllegalArgumentException`을 발생시킨다.
        - `[ERROR] 로또 구입 금액은 1,000원으로 나누어 떨어져야 합니다.`
    - [ ] 입력 금액이 1,000원으로 나누어 떨어지지 않는 다면 `IllegalArgumentException`을 발생시킨다.
        - `[ERROR] 로또 구입 금액은 1,000원으로 나누어 떨어져야 합니다.`

당첨 번호 입력 기능

- [ ] 쉼표(`,`)를 기준으로 당첨 번호를 입력 받는다.
    - 유효성 검사
    - [ ] 당첨 번호가 1 ~ 45의 숫자가 아니면 `IllegalArgumentException`을 발생시킨다.
        - `[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.`
    - [ ] 당첨 번호의 개수가 6개가 아니면 `IllegalArgumentException`을 발생시킨다.
        - `[ERROR] 로또 당첨 번호는 6개의 중복되지 않는 숫자여야 합니다.`
    - [ ] 중복된 당첨 번호가 있다면 `IllegalStateException`을 발생시킨다.
        - `[ERROR] 로또 당첨 번호는 6개의 중복되지 않는 숫자여야 합니다.`

보너스 번호 입력 기능

- [ ] 로또 당첨 보너스 번호를 입력 받는다.
    - 유효성 검사
    - [ ] 보너스 번호가 1 ~ 45의 숫자가 아니라면 `IllegalArgumentException`을 발생시킨다.
        - `[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.`
    - [ ] 보너스 번호가 당첨 번호와 중복된다면 `IllegalArgumentException`을 발생시킨다.
        - `[ERROR] 보너스 번호는 당첨 번호와 중복되지 않는 숫자여야 합니다.`

### 출력 기능

발행 로또 출력 기능

- [x] 중복되지 않는 6개의 1 ~ 45의 숫자를 오름차순으로 정렬해서 출력한다.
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

당첨 내역 출력 기능

- [x] 로또 당첨 현황 내역을 출력한다.
    ```text
    3개 일치 (5,000원) - 1개
    4개 일치 (50,000원) - 0개
    5개 일치 (1,500,000원) - 0개
    5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
    6개 일치 (2,000,000,000원) - 0개
    ```

수익률 출력 기능

- [x] 수익률을 소수저머 둘째 자리에서 반올림하여 출력한다.
    ```text
    총 수익률은 62.5%입니다.
    ```

예외 문구 출력 기능

- [x] 예외 발생시 `[ERROR]`로 시작하는 에러 문구를 출력한다.

### Model

Enum

- [x] `LottoRank`: 로또 등수를 저장하는 Enum 객체
    - [x] `FIRST`: 1등, 6개 일치, 2,000,000,000
    - [x] `SECOND`: 2등, 5개 일치 + 보너스, 30,000,000
    - [x] `THIRD`: 3등, 5개 일치, 1,500,000
    - [x] `FOURTH`: 4등, 4개 일치, 50,000
    - [x] `FIFTH`: 5등, 3개 일치, 5,000
    - [x] `description`: 출력 문자열을 만드는 메서드
    - [x] `of()`: 맞춘 개수에 따라서 등수를 반환하는 메서드

Class

- [x] `Lotto`: 로또 숫자를 저장하는 객체
    - [x] `numbers`: 로또 숫자 6개를 저장하는 리스트
    - 유효성 검사
    - [x] 로또 숫자의 개수가 6개가 아니라면 예외 처리
    - [x] 로또 번호에 중복된 숫자가 있는 경우 예외 처리
    - [x] 로또 번호가 1~45 사이의 숫자가 아니라면 예외 처리

- [x] `WinningLotto`: 당첨 로또 번호를 저장하는 객체
    - [x] `winningNumbers`: 당첨 로또를 저장하는 리스트
    - [x] `bonusNumber`: 보너스 번호
    - [x] `calRank()`: 로또가 당첨됬는지 계산하는 메서드
    - 유효성 검사
    - [x] 로또 숫자의 개수가 6개가 아니라면 예외 처리
    - [x] 로또 번호에 중복된 숫자가 있는 경우 예외 처리
    - [x] 로또 번호가 1~45 사이의 숫자가 아니라면 예외 처리
    - [x] 보너스 번호가 `winningNumbers`와 중복되는 경우 예외 처리

- [x] `LottoResult`: 로또 결과를 저장하는 객체
    - [x] `ranks`: 당첨된 로또의 결과를 저장하는 Map
    - [x] `getCount()`: 당첨된 로또의 개수를 구하는 메서드
    - [x] `totalPrize()`: 당첨된 로또의 전체 당첨금을 구하는 메서드
    - [x] `rateReturn()`: 로또의 수익률을 구하는 메서드

Service

- [x] `buyLottos()`: 로또 금액에 맞는 로또를 구매하는 메서드
    - `pickUniqueNumbersInRange()`을 활용하여 로또 생성
- [x] `calLottoNumbers()`: 로또 당첨 결과를 계산하는 메서드

Validator

- [ ] ~~`validateLottoNumbers()`: 중복된 로또 숫자를 검증하는 메서드~~
- [ ] ~~`validateLottoBonusNumber()`: 보너스 번호가 당첨 번호에 중복되는지 검증하는 메서드~~

### View

Enum

- [x] `GuidanceMessage`: 안내 문구를 저장하는 Enum 객체
    - [x] `LottoAmount`: `구입금액을 입력해 주세요.`
    - [x] `WinningLottoNumbers`: `당첨 번호를 입력해 주세요.`
    - [x] `BonusLottoNumber`: `보너스 번호를 입력해 주세요.`
    - [x] `Statistic`: `당첨 통계\n---`

Input

- [x] `printGuidanceMessage()`: 안내 문구를 출력하는 메서드
- [x] `getLottoInput()`: 모든 입력을 처리하는 메서드
    - [x] `camp.nextstep.edu.missionutils.Console`의 `readLine()` 사용
- [x] `printMyLottoNumbers()`: 구매한 로또의 개수와 번호들을 출력하는 메서드
- [x] `printMyWinningLotto()`: 현재 당첨된 로또의 통계를 출력하는 메서드
- [x] `printMyRateReturn()`: 수익률을 출력하는 메서드

Validator

- [x] `parseNumberInput()`: 로또 구매 금액 입력, 보너스 번호 입력을 검증하는 메서드
    - [x] 아무 입력이 없는 경우 예외 처리
    - [x] 숫자가 아닌 문자가 입력되는 경우 예외 처리
- [x] `parseNumbersInput()`: 로또 당첨 번호 입력을 검증하는 메서드
    - [x] 아무 입력이 없는 경우 예외 처리
    - [x] 숫자가 입력 되지 않은 경우 예외 처리

### Controller

- [x] `run()`: Service의 로직 처리, View에 결과 전달, 예외 처리
- [x] `createLottoNumbers()`: 로또 금액을 받고 로또를 생성하는 Controller
- [x] `createWinningLotto()`: 당첨 로또를 생성하는 Controller
- [x] `createWinningNumbers()`: 로또 당첨 번호를 받고 로또 당첨 번호를 생성하는 Controller
- [x] `createBonusNumber()`: 보너스 번호를 받고 오류 처리하는 Controller