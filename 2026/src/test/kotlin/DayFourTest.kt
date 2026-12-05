import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import org.example.DayFour
import org.example.DayFour.Color
import org.example.DayFour.replace

class DayFourTest :
    FunSpec({
        context("Barcode") {
            context("replace") {
                test("replaces the specified color") {
                    val initialBarcode: DayFour.Barcode = listOf(Color.RED, Color.ORANGE, Color.YELLOW)

                    val newBarcode = initialBarcode.replace(1, Color.GREEN)

                    newBarcode shouldBe listOf(Color.RED, Color.GREEN, Color.YELLOW)
                }
            }
        }
    })
