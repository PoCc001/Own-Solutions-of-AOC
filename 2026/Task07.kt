import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardOpenOption
import kotlin.io.path.deleteIfExists
import kotlin.io.path.writeLines

fun getAllNames(lines: List<String>): Set<String> {
    val names: MutableSet<String> = mutableSetOf()
    for (line in lines) {
        val split = line.split(" ")
        names += split[0]
        if (split[2] == "between") {
            names += split[3]
            names += split[5]
        } else if (split[2] != "at") {
            names += split[4]
        }
    }

    return names.toSet()
}

fun main() {
    aoc(7) {
        val fileName = "Day7Part1.smt"
        Paths.get(fileName).deleteIfExists()
        val smtFile = Files.createFile(Paths.get(fileName))
        +part {
            smtFile.writeLines(listOf("(set-logic QF_NRA)"), Charsets.UTF_8, StandardOpenOption.APPEND)
            for (name in getAllNames(lines)) {
                smtFile.writeLines(listOf("(declare-const ${name.lowercase()}x Real)", "(declare-const ${name.lowercase()}y Real)"), Charsets.UTF_8, StandardOpenOption.APPEND)
            }

            for (line in lines) {
                val split = line.split(" ")
                if (split[2] == "at") {
                    smtFile.writeLines(listOf("(assert (= ${split[0].lowercase()}x ${split[3].split(",")[0].toLong()}))",
                        "(assert (= ${split[0].lowercase()}y ${split[3].split(",")[1].toLong()}))"), Charsets.UTF_8, StandardOpenOption.APPEND)
                } else if (split[2] == "between") {
                    smtFile.writeLines(listOf("(assert (= (* 2 ${split[0].lowercase()}x) (+ ${split[3].lowercase()}x ${split[5].lowercase()}x)))",
                        "(assert (= (* 2 ${split[0].lowercase()}y) (+ ${split[3].lowercase()}y ${split[5].lowercase()}y)))"), Charsets.UTF_8, StandardOpenOption.APPEND)
                } else {
                    smtFile.writeLines(listOf("(assert (= ${split[0].lowercase()}x (+ ${split[4].lowercase()}x ${split[2].split(",")[0].toLong()})))",
                        "(assert (= ${split[0].lowercase()}y (+ ${split[4].lowercase()}y ${split[2].split(",")[1].toLong()})))"), Charsets.UTF_8, StandardOpenOption.APPEND)
                }
            }

            smtFile.writeLines(listOf("(check-sat) (get-model) (exit)"), Charsets.UTF_8, StandardOpenOption.APPEND)

            result = "Use an SMT solver on the file $smtFile to get the solution; search for shovelx and shovely"
        }

        +part {
            result = "Use an SMT solver on the file $smtFile to get the solution; search for xx and xy"
        }
    }
}