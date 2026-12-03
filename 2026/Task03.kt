fun main() {
    aoc(3) {
        val treePositions = input.coordinatesOf('#')
        +part {
            val treesWithRightNeighbours = treePositions.flatMap { t -> treePositions.filter { it.y == t.y && it.x > t.x }.map { it to t } }
            var squareCount = 0
            for ((t1, t2) in treesWithRightNeighbours) {
                if (t1.down(t2.x - t1.x) in treePositions && t2.down(t2.x - t1.x) in treePositions) {
                    squareCount++
                }
            }

            result = squareCount
        }

        +part {
            val treesWithNeighbours = treePositions.flatMap { t -> treePositions.filter { it.x < t.x && it.y <= t.y }.map { it to t } }.toSet()
            var squareCount = 0

            for ((t1, t2) in treesWithNeighbours) {
                val xDiff = t2.x - t1.x
                val yDiff = t2.y - t1.y

                val t3 = t1.down(xDiff).left(yDiff)
                val t4 = t2.down(xDiff).left(yDiff)

                if (t3 in treePositions && t4 in treePositions) {
                    squareCount++
                }
            }

            result = squareCount
        }
    }
}