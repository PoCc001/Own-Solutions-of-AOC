fun distance(t1 : Triple<Long, Long, Long>, t2 : Triple<Long, Long, Long>) = (t1.first - t2.first) * (t1.first - t2.first) +
        (t1.second - t2.second) * (t1.second - t2.second) + (t1.third - t2.third) * (t1.third - t2.third)

fun main() {
    aoc(8) {
        val coords = input.sequence.map { it.split(",").map(String::toLong) }.
            map { Triple(it[0], it[1], it[2]) }.toSet()
        val count = if (test >= 1) 10 else 1000
        val distances = mutableSetOf<Pair<Long, Set<Triple<Long, Long, Long>>>>()

        for (coord in coords) {
            for (coord2 in coords - coord) {
                distances += distance(coord, coord2) to setOf(coord, coord2)
            }
        }

        +part {
            val circuits = mutableSetOf<Set<Triple<Long, Long, Long>>>()
            for ((_, ts) in distances.sortedBy { it.first }.take(count)) {
                val first = ts.toList()[0]
                val second = ts.toList()[1]
                val circuit1 = circuits.find { first in it }
                val circuit2 = circuits.find { second in it }

                if (circuit1 == null) {
                    if (circuit2 == null) {
                        circuits += setOf(first, second)
                    } else {
                        circuits -= circuit2
                        circuits += circuit2 + first
                    }
                } else {
                    if (circuit2 == null) {
                        circuits -= circuit1
                        circuits += circuit1 + second
                    } else {
                        circuits -= circuit1
                        circuits -= circuit2
                        circuits += circuit1 + circuit2
                    }
                }
            }

            result = circuits.map { it.size }.sortedDescending().take(3).fold(1) { acc, s -> acc * s }
        }

        +part {
            val circuits = mutableSetOf<Set<Triple<Long, Long, Long>>>()
            var lastCoords = Triple(0L, 0L, 0L) to Triple(0L, 0L, 0L)

            for ((_, ts) in distances.sortedBy { it.first }) {
                val first = ts.toList()[0]
                val second = ts.toList()[1]
                val circuit1 = circuits.find { first in it }
                val circuit2 = circuits.find { second in it }

                if (circuit1 == null) {
                    if (circuit2 == null) {
                        circuits += setOf(first, second)
                    } else {
                        circuits -= circuit2
                        circuits += circuit2 + first
                    }
                } else {
                    if (circuit2 == null) {
                        circuits -= circuit1
                        circuits += circuit1 + second
                    } else {
                        circuits -= circuit1
                        circuits -= circuit2
                        circuits += circuit1 + circuit2
                    }
                }

                if (circuits.size == 1 && circuits.toList()[0].size == coords.size) {
                    lastCoords = first to second
                    break
                }
            }

            result = lastCoords.first.first * lastCoords.second.first
        }
    }
}