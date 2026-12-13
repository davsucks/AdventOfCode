import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import org.example.DaySeven

class DaySevenTest :
    FunSpec({
        context("parseLocation") {
            test("parses a location") {
                val input = "A is at 10606,13707"
                val location = DaySeven.parseLocation(input)

                location shouldBe
                    DaySeven.Instruction.Location(
                        "A",
                        DaySeven.Point(10606, 13707),
                    )
            }
        }

        context("parseRelative") {
            test("parses a relative instruction") {
                val input = "B is -17,-161 from A"
                val relative = DaySeven.parseRelative(input)

                relative shouldBe
                    DaySeven.Instruction.Relative(
                        "B",
                        DaySeven.Translation(-17, -161),
                        "A",
                    )
            }
        }

        context("parseBetween") {
            test("parses a between instruction") {
                val input = "SHOVEL is between F and C"
                val between = DaySeven.parseBetween(input)

                between shouldBe
                    DaySeven.Instruction.Between(
                        "SHOVEL",
                        "F",
                        "C",
                    )
            }
        }

        context("parseTranslation") {
            test("parses positive x and negative y") {
                val translation = DaySeven.parseTranslation("+17,-161")
                translation shouldBe DaySeven.Translation(17, -161)
            }

            test("parses negative x and positive y") {
                val translation = DaySeven.parseTranslation("-91,+60")
                translation shouldBe DaySeven.Translation(-91, 60)
            }

            test("parses 0,0") {
                val translation = DaySeven.parseTranslation("-0,+0")
                translation shouldBe DaySeven.Translation(0, 0)
            }
        }
    })
