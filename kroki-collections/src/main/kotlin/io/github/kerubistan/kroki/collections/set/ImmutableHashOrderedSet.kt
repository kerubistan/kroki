package io.github.kerubistan.kroki.collections.set

internal class ImmutableHashOrderedSet<T>(vararg items: T) : AbstractImmutableSet<T>() {

	private val items = items.copyOf().apply { sortedBy { it.hashCode() } }

	override val size: Int
		get() = items.size

	override fun isEmpty(): Boolean = items.isEmpty()

	override fun contains(element: T): Boolean {
		val hash = element.hashCode()

		TODO("not implemented")
	}

	override fun iterator(): Iterator<T> {
		TODO("not implemented")
	}
}