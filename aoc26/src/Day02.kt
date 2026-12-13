object Day02 : Day {


    @JvmStatic
    fun main(args: Array<String>) = solve(Day02)

    override fun task1(input: Input): Any {
        val program = input.text()
        var pos = 0
        for (wp in program) {
            pos = indexOf(wp, pos + 1)
        }
        return pos
    }

    override fun task2(input: Input): Any {
        val program = input.text().toMutableList()
        var pos = 0
        while (program.isNotEmpty()) {
            val wpi = program.indices.maxBy { indexOf(program[it], pos + 1) }
            pos = indexOf(program[wpi], pos + 1)
            program.removeAt(wpi)
        }
        return pos
    }

    private val waypoints: String = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv"

    private fun indexOf(wp: Char, startIndex: Int): Int {
        var laps = startIndex / waypoints.length
        val offset = startIndex % waypoints.length
        var next = waypoints.indexOf(wp, offset)
        if (next == -1) {
            next = waypoints.indexOf(wp)
            laps += 1
        }
        return laps * waypoints.length + next
    }
}
