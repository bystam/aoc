
object Day01: Day {

    @JvmStatic
    fun main(args: Array<String>) = solve(Day01)

    override fun task1(input: Input): Any {
        return input.lines.map {
            it.toInt()
        }.fold(mutableMapOf<Int, Int>(), { acc, id ->
            acc.also {
                it[id] = (it[id] ?: 0) + 1
            }
        })
            .entries.sortedByDescending { it.value }
            .take(3).map { it.key }
            .let { (a, b, c) ->
                a * b * c
            }
    }

    override fun task2(input: Input): Any {
        return input.lines.map {
            it.toInt()
        }.fold(mutableMapOf<Int, Int>(), { acc, id ->
            acc.also {
                it[id] = (it[id] ?: 0) + 1
            }
        })
            .entries.sortedBy { it.value }
            .take(3).map { it.key }
            .let { (a, b, c) ->
                a * b * c
            }
    }
}
