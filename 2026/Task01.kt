fun main() {
    aoc(1) {
        val items = input.sequence.map { it.toLong() }
        val itemsWithCount: MutableList<Pair<Long, Int>> = mutableListOf()
        for (item in items) {
            val itemInCountList = itemsWithCount.find { it.first == item }
            if (itemInCountList == null) {
                itemsWithCount += item to 1
            } else {
                itemsWithCount.removeAll { it.first == item }
                itemsWithCount += item to itemInCountList.second + 1
            }
        }
        +part {
            itemsWithCount.sortByDescending { it.second }
            result = itemsWithCount[0].first * itemsWithCount[1].first * itemsWithCount[2].first
        }

        +part {
            itemsWithCount.sortBy { it.second }
            result = itemsWithCount[0].first * itemsWithCount[1].first * itemsWithCount[2].first
        }
    }
}
