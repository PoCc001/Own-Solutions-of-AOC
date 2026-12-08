import kotlin.math.sqrt

fun getPartBounds(index: Long, startString: String) : Pair<Pair<Long, Long>, Pair<Long, Long>> {
    if (index < startString.length) {
        return (index to index) to (index to index)
    } else {
        val n = (-0.5 + sqrt((index - startString.length) * 2 + 0.25)).toLong()
        return (n to n + n) to ((n * n + n) / 2 + startString.length to ((n + 1) * (n + 1) + n + 1) / 2 - 1 + startString.length)
    }
}

fun main() {
    aoc(8) {
        +part {
            var longString = lines[0].split(" ")[1]
            val start = lines[1].split(" ")[2].toInt()
            val length = lines[2].split(" ")[2].toInt()

            var i = 0
            while (longString.length < start + length) {
                longString += longString.substring(i, i + i + 1).reversed()
                i++
            }

            result = longString.substring(start - 1, start + length - 1)
        }

        +part {
            val startString = lines[0].split(" ")[1]
            val start = lines[1].split(" ")[2].toLong() + 100000000000000L
            val length = lines[2].split(" ")[2].toLong()

            val passPasswordWord = StringBuilder()

            for (i in start-1..<start + length - 1) {
                var newI = i
                while (newI >= startString.length) {
                    val bounds = getPartBounds(newI, startString)
                    newI = bounds.first.second - (newI - bounds.second.first)
                }
                passPasswordWord.append(startString[newI.toInt()])
            }

            result = passPasswordWord.toString()
        }
    }
}