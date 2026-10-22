package io.github.kerubistan.kroki.collections.set

internal class ImmutableOrderedSet<T : Comparable<T>> (vararg  items : T) : Set<T> {
	val orderedItems = items.copyOf()

	init {
		orderedItems.sort()
	}

	override val size: Int = items.size

	override fun isEmpty(): Boolean = false

	override fun contains(element: T): Boolean = contains(element, 0, orderedItems.lastIndex)

	fun contains(element: T, start: Int, end: Int): Boolean {
		val half = (start + end) / 2
		val comparison = orderedItems[half].compareTo(element)
		return when {
			comparison == 0 ->  true
			comparison < 0 -> contains(element, start, half)
			else ->  contains(element, half, end)
		}
	}

	override fun iterator(): Iterator<T> =
		orderedItems.iterator()

	override fun containsAll(elements: Collection<T>): Boolean = elements.all { this.contains(it) }
}