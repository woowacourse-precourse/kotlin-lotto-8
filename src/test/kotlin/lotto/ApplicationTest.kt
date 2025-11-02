package lotto

import camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest
import camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest
import camp.nextstep.edu.missionutils.test.NsTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ApplicationTest : NsTest() {
    @Test
    fun `기능 테스트`() {
        assertRandomUniqueNumbersInRangeTest(
            {
                run("8000", "1,2,3,4,5,6", "7")
                assertThat(output()).contains(
                    "8개를 구매했습니다.",
                    "[8, 21, 23, 41, 42, 43]",
                    "[3, 5, 11, 16, 32, 38]",
                    "[7, 11, 16, 35, 36, 44]",
                    "[1, 8, 11, 31, 41, 42]",
                    "[13, 14, 16, 38, 42, 45]",
                    "[7, 11, 30, 40, 42, 43]",
                    "[2, 13, 22, 32, 38, 45]",
                    "[1, 3, 5, 14, 22, 45]",
                    "3개 일치 (5,000원) - 1개",
                    "4개 일치 (50,000원) - 0개",
                    "5개 일치 (1,500,000원) - 0개",
                    "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                    "6개 일치 (2,000,000,000원) - 0개",
                    "총 수익률은 62.5%입니다."
                )
            },
            listOf(8, 21, 23, 41, 42, 43),
            listOf(3, 5, 11, 16, 32, 38),
            listOf(7, 11, 16, 35, 36, 44),
            listOf(1, 8, 11, 31, 41, 42),
            listOf(13, 14, 16, 38, 42, 45),
            listOf(7, 11, 30, 40, 42, 43),
            listOf(2, 13, 22, 32, 38, 45),
            listOf(1, 3, 5, 14, 22, 45)
        )
    }

    @Test
    fun `기능 테스트 - 3000원, 2등 1개`() {
        assertRandomUniqueNumbersInRangeTest(
            {
                run("3000", "1,2,3,4,5,6", "7")
                assertThat(output()).contains(
                    "3개를 구매했습니다.",
                    "5개 일치, 보너스 볼 일치 (30,000,000원) - 1개",
                    "총 수익률은 1000000.0%입니다."
                )
            },
            listOf(1, 2, 3, 4, 5, 7),
            listOf(8, 9, 10, 11, 12, 13),
            listOf(14, 15, 16, 17, 18, 19)
        )
    }

    @Test
    fun `기능 테스트 - 3000원, 5등 1개, 반올림 테스트 1`() {
        assertRandomUniqueNumbersInRangeTest(
            {
                run("3000", "1,2,3,4,5,6", "7")
                assertThat(output()).contains(
                    "3개를 구매했습니다.",
                    "3개 일치 (5,000원) - 1개",
                    "총 수익률은 166.7%입니다."
                )
            },
            listOf(1, 2, 3, 9, 10, 7),
            listOf(8, 9, 10, 11, 12, 13),
            listOf(14, 15, 16, 17, 18, 19)
        )
    }

    @Test
    fun `기능 테스트 - 6000원, 5등 1개, 반올림 테스트 2`() {
        assertRandomUniqueNumbersInRangeTest(
            {
                run("6000", "1,2,3,4,5,6", "7")
                assertThat(output()).contains(
                    "6개를 구매했습니다.",
                    "3개 일치 (5,000원) - 1개",
                    "총 수익률은 83.3%입니다."
                )
            },
            listOf(1, 2, 3, 9, 10, 7),
            listOf(8, 9, 10, 11, 12, 13),
            listOf(14, 15, 16, 17, 18, 19),
            listOf(14, 15, 16, 17, 18, 19),
            listOf(14, 15, 16, 17, 18, 19),
            listOf(14, 15, 16, 17, 18, 19)
        )
    }

    @Test
    fun `기능 테스트 - 1000원, 1등 1개`() {
        assertRandomUniqueNumbersInRangeTest(
            {
                run("1000", "10,11,12,13,14,15", "45")
                assertThat(output()).contains(
                    "1개를 구매했습니다.",
                    "[10, 11, 12, 13, 14, 15]",
                    "6개 일치 (2,000,000,000원) - 1개",
                    "총 수익률은 200000000.0%입니다."
                )
            },
            listOf(10, 11, 12, 13, 14, 15)
        )
    }

    @Test
    fun `기능 테스트 - 14000원, 5등 2개, 4등 1개, 3등 1개, 1등 1개`() {
        assertRandomUniqueNumbersInRangeTest(
            {
                run("14000", "1,2,3,4,5,6", "7")
                assertThat(output()).contains(
                    "14개를 구매했습니다.",
                    "3개 일치 (5,000원) - 2개",
                    "4개 일치 (50,000원) - 1개",
                    "5개 일치 (1,500,000원) - 1개",
                    "6개 일치 (2,000,000,000원) - 1개",
                    "총 수익률은 14296857.1%입니다."
                )
            },
            listOf(1, 2, 3, 40, 41, 42),
            listOf(1, 2, 3, 4, 43, 44),
            listOf(1, 2, 3, 4, 5, 45),
            listOf(1, 2, 3, 10, 11, 12),
            listOf(8, 9, 10, 11, 12, 13),
            listOf(14, 15, 16, 17, 18, 19),
            listOf(20, 21, 22, 23, 24, 25),
            listOf(26, 27, 28, 29, 30, 31),
            listOf(32, 33, 34, 35, 36, 37),
            listOf(38, 39, 40, 41, 42, 43),
            listOf(1, 2, 3, 4, 5, 6),
            listOf(7, 8, 9, 10, 11, 12),
            listOf(13, 14, 15, 16, 17, 18),
            listOf(19, 20, 21, 22, 23, 24)
        )
    }

    @Test
    fun `예외 테스트`() {
        assertSimpleTest {
            runException("1000j")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 구매 금액이 1000원 단위 아님`() {
        assertSimpleTest {
            runException("5600")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 구매 금액이 양수가 아님`() {
        assertSimpleTest {
            runException("0")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 당첨 번호가 6개가 아님`() {
        assertSimpleTest {
            runException("1000", "1,2,3,4,5")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 당첨 번호에 중복이 포함됨`() {
        assertSimpleTest {
            runException("1000", "1,2,3,4,5,5")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 당첨 번호 범위 벗어남`() {
        assertSimpleTest {
            runException("1000", "1,2,3,4,5,46")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 보너스 번호가 숫자가 아님`() {
        assertSimpleTest {
            runException("1000", "1,2,3,4,5,6", "a")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 보너스 번호 범위 벗어남`() {
        assertSimpleTest {
            runException("1000", "1,2,3,4,5,6", "0")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 보너스 번호가 당첨 번호와 중복`() {
        assertSimpleTest {
            runException("1000", "1,2,3,4,5,6", "6")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    @Test
    fun `예외 테스트 - 빈 입력이 들어옴`() {
        assertSimpleTest {
            runException("1000", "", "7")
            assertThat(output()).contains(ERROR_MESSAGE)
        }
    }

    override fun runMain() {
        main()
    }

    companion object {
        private const val ERROR_MESSAGE: String = "[ERROR]"
    }
}
