data class MutableMultiSet<T> (val set : MutableSet<Pair<T, Long>>, override val size: Int) : MutableCollection<Pair<T, Long>> {
    constructor(set : MutableSet<Pair<T, Long>>) : this(set, set.size)
    constructor(set : Collection<T>) : this(set.map { it to 1L }.toMutableSet())

    override fun iterator() = set.iterator()

    override fun add(element: Pair<T, Long>): Boolean {
        val tn = set.find { it.first == element.first }
        if (tn != null) {
            set.remove(tn)
        }
        val n = tn?.second ?: 0
        return set.add(element.first to element.second + n)
    }

    override fun remove(element: Pair<T, Long>): Boolean {
        val tn = set.find { it.first == element.first }
        if (tn != null) {
            set.remove(tn)
            if (element.second < tn.second) {
                set += element.first to tn.second - element.second
            }
            return true
        } else {
            return false
        }
    }

    override fun addAll(elements: Collection<Pair<T, Long>>): Boolean {
        elements.forEach { add(it) }
        return elements.isNotEmpty()
    }

    override fun removeAll(elements: Collection<Pair<T, Long>>) = elements.fold(false) { acc, e -> remove(e) || acc }

    override fun retainAll(elements: Collection<Pair<T, Long>>) = set.retainAll { elements.map { e -> e.first }.contains(it.first) }

    override fun clear() = set.clear()

    override fun isEmpty() = set.isEmpty()

    override fun contains(element: Pair<T, Long>) = set.contains(element)

    override fun containsAll(elements: Collection<Pair<T, Long>>): Boolean {
        for ((e, n) in elements) {
            val en = set.find { it.first == e }
            if (en != null) {
                if (n > en.second) {
                    return false
                }
            } else {
                return false
            }
        }

        return true
    }
}

fun main() {
    aoc(7) {
        val splitters = input.coordinatesOf('^').toSet()
        val lowestYCoord = splitters.maxOf { it.y }
        +part {
            var beams = input.coordinatesOf('S').toMutableSet()

            var splitCount = 0

            repeat(lowestYCoord) {
                val newBeams = mutableSetOf<Coordinate>()
                val oldBeams = mutableSetOf<Coordinate>()
                for (beam in beams) {
                    if (splitters.contains(beam.down())) {
                        oldBeams += beam
                        newBeams += beam.left()
                        newBeams += beam.right()
                        splitCount++
                    }
                }

                beams += newBeams
                beams -= oldBeams
                beams = beams.map { it.down() }.toMutableSet()
            }

            result = splitCount
        }

        +part {
            var beams = MutableMultiSet(input.coordinatesOf('S'))

            repeat(lowestYCoord + 1) {
                val newBeams = MutableMultiSet<Coordinate>(mutableSetOf())
                val oldBeams = MutableMultiSet<Coordinate>(mutableSetOf())
                for ((beam, times) in beams) {
                    if (splitters.contains(beam)) {
                        oldBeams += beam to times
                        newBeams += beam.left() to times
                        newBeams += beam.right() to times
                    }
                }

                beams -= oldBeams
                beams += newBeams

                beams = MutableMultiSet(beams.map { it.first.down() to it.second }.toMutableSet())
            }

            result = beams.sumOf { it.second }
        }
    }
}