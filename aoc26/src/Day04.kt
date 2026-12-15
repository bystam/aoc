
object Day04: Day {

    @JvmStatic
    fun main(args: Array<String>) = solve(Day04)

    override fun task1(input: Input): Any {
        var total = 0
        outer@for (barcode in input.lines) {
            for (length in (1..barcode.length)) {
                val hit = (0..<length).all { index ->
                    canBeRepeated(barcode, barcode[index], index, length)
                }
                if (hit) {
                    total += length
                    continue@outer
                }
            }
        }

        return total
    }

    private val vocabulary = "roygbv"

    override fun task2(input: Input): Any {
        val barcode = input.lines.joinToString("")
        outer@for (length in (1..barcode.length)) {
            val hit = (0..<length).all { index ->
                canBeRepeated(barcode, barcode[index], index, length)
            }
            if (hit) {
                return length
            }
        }
        error("wtf")
    }

    private fun canBeRepeated(barcode: String, char: Char, index: Int, length: Int): Boolean {
        if (char != '?') {
            for (i in (index..<barcode.length step length)) {
                if (barcode[i] != char && barcode[i] != '?') {
                    return false
                }
            }
            return true
        } else {
            return vocabulary.any { c ->
                canBeRepeated(barcode, c, index, length)
            }
        }
    }
}
