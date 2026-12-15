object Day03 : Day {

    @JvmStatic
    fun main(args: Array<String>) = solve(Day03)

    override fun task1(input: Input): Any {
        val grid = Grid2D.charMatrix(input.lines)
        var squares = 0
        for (size in (1..minOf(grid.height, grid.width))) {
            for (p in grid.allPoints()) {
                if (grid.hasSquare(p, Vec2D(size, 0)) != null) {
                    squares += 1
                }
            }
        }
        return squares
    }

    override fun task2(input: Input): Any {
        val grid = Grid2D.charMatrix(input.lines)
        val squares = mutableSetOf<Set<Point2D>>()
        for (size in (1..minOf(grid.height, grid.width))) {
            for (p in grid.allPoints()) {
                grid.hasSquare(p, Vec2D(size, 0))?.let {
                    squares += it
                }
                for (side in (1..size)) {
                    grid.hasSquare(p, Vec2D(size, side))?.let {
                        squares += it
                    }
                    grid.hasSquare(p, Vec2D(side, size))?.let {
                        squares += it
                    }
                }

            }
        }
        return squares.size
    }

    private fun Grid2D<Char>.hasSquare(at: Point2D, side: Vec2D): Set<Point2D>? {
        val p1 = at
        val p2 = p1 + side
        val p3 = p2 + side.rotated(Rotation90.CLOCKWISE)
        val p4 = p3 + side.rotated(Rotation90.CLOCKWISE).rotated(Rotation90.CLOCKWISE)
        return if (getSafe(p1) == '#' &&
            getSafe(p2) == '#' &&
            getSafe(p3) == '#' &&
            getSafe(p4) == '#'
        ) setOf(p1, p2, p3, p4) else null
    }
}
