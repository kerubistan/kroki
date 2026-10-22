package io.github.kerubistan.kroki.collections.common

abstract class AbstractImmutableCollection<T> : Set<T> {
	override fun containsAll(elements: Collection<T>): Boolean = elements.all { contains(it) }
}