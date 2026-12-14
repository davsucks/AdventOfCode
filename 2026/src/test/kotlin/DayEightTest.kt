import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import org.example.DayEight

class DayEightTest : FunSpec({
    context("parseInput") {
        test("parses input") {
            val input = listOf("Seed: abcdfgh", "Password start: 1432", "Password length: 12")
            val parsed = DayEight.parseInput(input)

            parsed.seed shouldBe "abcdfgh"
            parsed.start shouldBe 1432
            parsed.length shouldBe 12
        }
    }
})