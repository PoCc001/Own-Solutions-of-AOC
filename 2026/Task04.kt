import java.util.Optional

fun main() {
    aoc(4) {
        +part {
            var instructionCount = 0

            for (line in input.content) {
                val lineInstrCnt = line.toSet().filterNot { c -> c == '?' }.count()
                if (lineInstrCnt <= 1) {
                    instructionCount++
                } else {
                    testInstrLoop@for (testInstrCount in lineInstrCnt..line.length) {
                        if (testInstrCount == line.length) {
                            instructionCount += testInstrCount
                            break
                        }
                        for (i in 0..<testInstrCount) {
                            var c: Optional<Char> = Optional.empty()
                            for (j in 0..line.length / testInstrCount) {
                                val currC = line.getOrElse(i + j * testInstrCount) { '?' }
                                if (c.isPresent && c.get() != currC && currC != '?') {
                                    continue@testInstrLoop
                                }
                                c = if (currC == '?') c else Optional.of(currC)
                            }
                        }
                        instructionCount += testInstrCount
                        break
                    }
                }
            }

            result = instructionCount
        }

        +part {
            val barcode = input.content.joinToString("")
            var instructionCount = 0

            val lineInstrCnt = barcode.toSet().filterNot { c -> c == '?' }.count()
            if (lineInstrCnt <= 1) {
                instructionCount++
            } else {
                testInstrLoop@for (testInstrCount in lineInstrCnt..barcode.length) {
                    if (testInstrCount == barcode.length) {
                        instructionCount += testInstrCount
                        break
                    }
                    for (i in 0..<testInstrCount) {
                        var c: Optional<Char> = Optional.empty()
                        for (j in 0..barcode.length / testInstrCount) {
                            val currC = barcode.getOrElse(i + j * testInstrCount) { '?' }
                            if (c.isPresent && c.get() != currC && currC != '?') {
                                continue@testInstrLoop
                            }
                            c = if (currC == '?') c else Optional.of(currC)
                        }
                    }
                    instructionCount += testInstrCount
                    break
                }
            }

            result = instructionCount
        }
    }
}