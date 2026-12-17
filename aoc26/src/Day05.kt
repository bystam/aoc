import kotlin.text.digitToChar

object Day05: Day {

    @JvmStatic
    fun main(args: Array<String>) = solve(Day05)

    override fun task1(input: Input): Any {
        val buttons = input.text().splitIgnoreEmpty(" ").map { Button.from(it) }
        val values = mutableSetOf<Int>()
        for (a in buttons) {
            values += produce(listOf(a))
            for (b in buttons) {
                values += produce(listOf(a, b))
                for (c in buttons) {
                    values += produce(listOf(a, b, c))
                }
            }
        }
        return values.sum()
    }

    private fun produce(presses: List<Button>): Int {
        var value = 0
        for (b in presses) {
            value = next(value, b)
        }
        return value
    }

    override fun task2(input: Input): Any {
        val buttons = input.text().splitIgnoreEmpty(" ").map { Button.from(it) }
        val queue = mutableListOf(0)

        val visited = mutableSetOf<Int>()
        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            visited += current
            for (b in buttons) {
                val next = next(current, b)
                if (next <= 9_999 && next !in visited) {
                    queue += next
                }
            }
        }
        return visited.sum()
    }

    private fun next(current: Int, b: Button): Int = when (b) {
        is Append -> current * 10 + b.digit
        Backspace -> current / 10
        is Divide -> current / b.divisor
        is Multiply -> current * b.factor
        Octalify ->  (current.toString(8)).toInt(10)
        is Replace ->  (current.toString().replace(b.from.digitToChar(), b.to.digitToChar())).toInt()
    }

    sealed interface Button {
        companion object {
            fun from(string: String): Button {
                val inner = string.substring(1, string.lastIndex)
                return when {
                    inner == "bksp" -> Backspace
                    inner == "oct" -> Octalify
                    inner.startsWith("*") -> Multiply(inner.removePrefix("*").toInt())
                    inner.startsWith("/") -> Divide(inner.removePrefix("/").toInt())
                    inner.contains("->") -> inner.split("->").let { (a, b) -> Replace(a.toInt(), b.toInt()) }
                    else -> Append(inner.toInt())
                }
            }
        }
    }

    data class Append(
        val digit: Int,
    ) : Button
    data class Multiply(
        val factor: Int,
    ) : Button
    data class Divide(
        val divisor: Int,
    ) : Button
    data class Replace(
        val from: Int,
        val to: Int,
    ) : Button
    data object Octalify : Button
    data object Backspace : Button
}
