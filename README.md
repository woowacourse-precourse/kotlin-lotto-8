# kotlin-lotto-precourse
 
## **로또**  
 
## 간단한 로또 발매기를 구현한다 

--- 

## 📝 구현할 기능 목록

### 1.입력
    1-1 로또 구입 금액을 입력받는다.  
    
    - 구입 금액은 1,000원 단위로 입력받을수 있다. 

    1-2 당첨 번호를 입력받는다.
    
    - 번호는 쉼표(,)를 기준으로 구분한다. 

    1-3 보너스 번호를 입력받는다. 

---
### 2.출력
    
    2-1 발행한 로또 수량 및 번호를 출력한다 
    
    - 로또 번호는 오름차순으로 정렬

    2-2 당첨 내역과 수익률을 출력한다 

    2-3 수익률은 소수점 둘째 자리에서 반올림해서 출력한다

    2-4 예외 상황 시 에러 문구를 출력해야 한다. 단, 에러 문구는 "[ERROR]"로 시작해야 한다. 
---

### 3. 예외처리

* ### 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨후 애플리케이션은 종료되어야 한다. "[ERROR]"로 시작하는 에러 메시지를 출력 후 그 부분부터 입력을 다시 받는다.
* ### Exception이 아닌 IllegalArgumentException, IllegalStateException 등과 같은 명확한 유형을 처리한다.

  ### IllegalArgumentException 예외 케이스
      1. 로또 구입 금액 입력
        
      - 숫자로 변환할수 없는 문자 
  
      - 빈 문자
         
      - 1,000원으로 나누어 떨어지지 않는 경우 예외 처리
  
  
      2. 당첨 번호 입력 
  
      - 쉼표가 없는 문자열 
  
      - 쉼표로 분리한 문자 리스트 중에 예외가 발생할 경우
  
      - 리스트의 크기가 6개가 아닌경우  
  
      - 로또 범위 1~45가 아닌 숫자가 리스트 안에 있을 경우 당첨이 될수 없으므로 예외 처리 
   
      - 당첨 번호가 중복된 숫자 인경우 

        
      3. 보너스 번호 입력 

      - 숫자로 변환할수 없는 문자 

      - 빈 문자
         
      - 로또 범위 1~45가 아닌 숫자가 리스트 안에 있을 경우 당첨이 될수 없으므로 예외 처리

      - 보너스 번호는 로또 번호와 중복 될수 없다

### IllegalStateException 발생 케이스

    1. **로또 티켓 중복 구매 시도**
    - 이미 구매된 상태에서 다시 구매를 시도하면 발생
  

    2. **티켓 구매 이전에 당첨번호/보너스 등록 시도**
    - 구매 절차 없이 당첨 번호 또는 보너스 번호를 등록하면 발생


    3. **당첨 번호를 두 번 이상 등록 시도**
    - 당첨 번호는 한 번만 등록 가능


    4. **당첨 번호(6개) 등록 전에 보너스 번호 설정 시도**
    - 보너스는 당첨 6개 등록 후에만 가능


    5. **보너스 번호를 두 번 이상 등록 시도**
    - 보너스 번호는 한 번만 등록 가능


    6. **미완료 상태에서 결과 계산 시도**
    - 당첨 번호 6개 + 보너스 번호 1개가 모두 등록되지 않은 상태에서 `evaluateResults()` 호출



## 지켜야 할 사항 
## 1. 제공된 Lotto 클래스를 사용하여 구현해야 한다.
## 2. Lotto에 numbers 이외의 필드(인스턴스 변수)를 추가할 수 없다.
## 3. numbers의 접근 제어자인 private은 변경할 수 없다.

## 설계
```declarative
src/
├─ main
│  └─ kotlin
│     └─ lotto
│        ├─ controller
│        │  └─ LottoController.kt
│        ├─ domain
│        │  ├─ dto
│        │  │  ├─ LottoMatchResultDto.kt
│        │  │  ├─ LottoResultDto.kt
│        │  │  └─ LottoTicketDto.kt
│        │  ├─ lotto
│        │  │  ├─ Lotto.kt
│        │  │  ├─ LottoDraw.kt
│        │  │  ├─ LottoNumberGenerator.kt
│        │  │  ├─ LottoRank.kt
│        │  │  └─ LottoText.kt
│        │  ├─ numbers
│        │  │  ├─ BonusNumber.kt
│        │  │  ├─ Numeric.kt
│        │  │  ├─ WinnerNumber.kt
│        │  │  └─ WinnerNumbers.kt
│        │  ├─ result
│        │  │  └─ LottoMatchResult.kt
│        │  └─ exception
│        │     └─ ErrorMessage.kt
│        ├─ service
│        │  └─ LottoService.kt
│        ├─ utils
│        │  ├─ NumbersProvider.kt
│        │  └─ RandomNumberProvider.kt
│        ├─ view
│        │  ├─ InputView.kt
│        │  ├─ OutputView.kt
│        │  ├─ ReportTemplate.kt
│        │  └─ UiText.kt
│        ├─ Price.kt
|        └─ Application.kt
└─ test
   └─ kotlin
      └─ lotto
         ├─ domain
         │  ├─ result
         │  │  ├─ BonusNumberTest.kt
         │  │  ├─ LottoMatchingTest.kt
         │  │  ├─ LottoMatchResultTest.kt
         │  │  ├─ WinnerNumbersTest.kt
         │  │  └─ WinnerNumberTest.kt
         │  └─ PriceTest.kt
         ├─ service
         │  └─ LottoServiceStateTest.kt
         ├─ ApplicationTest.kt
         └─ LottoTest.kt


```

