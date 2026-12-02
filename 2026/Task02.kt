fun main() {
    aoc(2) {
        val distances: Map<Pair<Char, Char>, Int> = mapOf(
            ('r' to 'r') to 6,
            ('r' to 'o') to 1,
            ('r' to 'y') to 2,
            ('r' to 'g') to 3,
            ('r' to 'b') to 4,
            ('r' to 'v') to 5,

            ('o' to 'r') to 5,
            ('o' to 'o') to 6,
            ('o' to 'y') to 1,
            ('o' to 'g') to 2,
            ('o' to 'b') to 3,
            ('o' to 'v') to 4,

            ('y' to 'r') to 4,
            ('y' to 'o') to 5,
            ('y' to 'y') to 6,
            ('y' to 'g') to 1,
            ('y' to 'b') to 2,
            ('y' to 'v') to 3,

            ('g' to 'r') to 3,
            ('g' to 'o') to 4,
            ('g' to 'y') to 5,
            ('g' to 'g') to 6,
            ('g' to 'b') to 1,
            ('g' to 'v') to 2,

            ('b' to 'r') to 2,
            ('b' to 'o') to 3,
            ('b' to 'y') to 4,
            ('b' to 'g') to 5,
            ('b' to 'b') to 6,
            ('b' to 'v') to 1,

            ('v' to 'r') to 1,
            ('v' to 'o') to 2,
            ('v' to 'y') to 3,
            ('v' to 'g') to 4,
            ('v' to 'b') to 5,
            ('v' to 'v') to 6)

        val contentWithR = "r" + input.content[0]
        +part {
            val nextVisitedWayPoints = mutableListOf<Pair<Char, Char>>()
            for (i in 0..<contentWithR.length-1) {
                nextVisitedWayPoints += contentWithR[i] to contentWithR[i + 1]
            }
            result = nextVisitedWayPoints.fold(0) {
                acc, wps -> acc + (distances[wps]?: error("This should not happen!"))
            }
        }

        +part {
            val rearrangedProgram = contentWithR.toList().sortedWith { c1, c2 -> distances['r' to c1]!! - distances['r' to c2]!! }.reversed().joinToString("")
            val nextVisitedWayPoints = mutableListOf<Pair<Char, Char>>()
            for (i in 0..<rearrangedProgram.length-1) {
                nextVisitedWayPoints += rearrangedProgram[i] to rearrangedProgram[i + 1]
            }
            result = nextVisitedWayPoints.fold(0) {
                    acc, wps -> acc + (distances[wps]?: error("This should not happen!"))
            }
        }
    }
}