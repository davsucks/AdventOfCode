import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import org.example.DayFive
import org.example.DayFive.Screen as Screen

class DayFiveTest :
    FunSpec({
        context("Numeric") {
            val button = DayFive.Numeric(5)

            test("has an error if number is greater than 9") {
                shouldThrow<IllegalArgumentException> {
                    DayFive.Numeric(10)
                }
            }

            test("replaces 0 with the operand") {
                val screen: Screen = "0"
                button.press(screen) shouldBe "5"
            }

            test("appends five to the screen") {
                val screen: Screen = "3"
                button.press(screen) shouldBe "35"
            }
        }

        context("Multiply") {
            val button = DayFive.Multiply(3)

            test("has an error if number is greater than 9") {
                shouldThrow<IllegalArgumentException> {
                    DayFive.Multiply(10)
                }
            }

            test("multiples the screen by the operand") {
                val screen: Screen = "4"

                button.press(screen) shouldBe "12"
            }
        }

        context("Divide") {
            val button = DayFive.Divide(2)

            test("has an error if number is greater than 9") {
                shouldThrow<IllegalArgumentException> {
                    DayFive.Divide(10)
                }
            }

            test("divides the screen by the operand") {
                val screen: Screen = "4"

                button.press(screen) shouldBe "2"
            }

            test("rounds down when division is odd") {
                val screen: Screen = "11"

                button.press(screen) shouldBe "5"
            }
        }

        context("Replace") {
            val button = DayFive.Replace(2, 5)

            test("has an error if 'old' is greater than 9") {
                shouldThrow<IllegalArgumentException> {
                    DayFive.Replace(10, 1)
                }
            }

            test("has an error if 'new' is greater than 9") {
                shouldThrow<IllegalArgumentException> {
                    DayFive.Replace(1, 10)
                }
            }

            test("replaces 'old' with 'new' on screen") {
                val screen: Screen = "1234567890987654321"

                button.press(screen) shouldBe "1534567890987654351"
            }
        }

        context("Oct") {
            val button = DayFive.Oct()

            test("converts screen to octal representation") {
                val screen: Screen = "123"

                button.press(screen) shouldBe "173"
            }
        }

        context("Backspace") {
            val button = DayFive.Backspace()

            test("removes last number on screen") {
                val screen: Screen = "123"

                button.press(screen) shouldBe "12"
            }

            test("zeroes out final number on screen") {
                val screen: Screen = "3"

                button.press(screen) shouldBe "0"
            }
        }
    })
