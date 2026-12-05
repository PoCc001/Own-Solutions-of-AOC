fun main() {
    aoc(5) {
        val buttonFunctions: Set<(Long) -> Long> = input.content[0].split(" ").map{ it.substring(1, it.length - 1) }.map{
            when {
                it.all { c -> c.isDigit() } ->
                    { l: Long -> l * 10L + it.toLong() }
                it[0] == '*' ->
                    { l: Long -> l * it.substring(1).toLong() }
                it[0] == '/' ->
                    { l: Long -> l / it.substring(1).toLong() }
                it == "bksp" ->
                    { l: Long -> l / 10L }
                it == "oct" ->
                    { l: Long -> l.toString(8).toLong() }
                else -> {
                    val nums = it.split("->")
                    val num1 = nums[0].toInt()
                    val num2 = nums[1].toCharArray()[0]
                    { l: Long -> l.toString().map { d -> if (d.digitToInt() == num1) {num2} else {d} }.joinToString("").toLong() }
                }
            }
        }.toSet()
        +part {
            val allNums = mutableSetOf(0L)
            for (buttonFunction in buttonFunctions) {
                allNums += buttonFunction(0L)
            }
            val allNums1 = mutableSetOf<Long>()
            for (buttonFunction in buttonFunctions) {
                for (num in allNums) {
                    allNums1 += buttonFunction(num)
                }
            }
            allNums.addAll(allNums1)
            val allNums2 = mutableSetOf<Long>()
            for (buttonFunction in buttonFunctions) {
                for (num in allNums) {
                    allNums2 += buttonFunction(num)
                }
            }
            allNums.addAll(allNums2)

            result = allNums.sum()
        }

        +part {
            val allNums = mutableSetOf(0L)
            var newNums: Set<Long> = setOf(0L)

            while (newNums.isNotEmpty()) {
                val nns = mutableSetOf<Long>()
                for (buttonFunction in buttonFunctions) {
                    for (num in newNums) {
                        val newNum = buttonFunction(num)
                        if (newNum < 10000L) {
                            nns += newNum
                        }
                    }
                }
                newNums = nns.filterNot { it in allNums }.toSet()
                allNums.addAll(nns)
            }

            result = allNums.sum()
        }
    }
}