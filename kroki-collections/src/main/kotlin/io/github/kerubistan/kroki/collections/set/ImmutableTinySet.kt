package io.github.kerubistan.kroki.collections.set

class ImmutableTinySet<T>(private val first: T, private val second: T) : AbstractImmutableSet<T>() {
	override val size: Int = 2

	override fun isEmpty(): Boolean = false

	override fun contains(element: T): Boolean = element == first || element == second

	override fun iterator(): Iterator<T> = ImmutableTinySetIterator(first, second)
}