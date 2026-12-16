package io.github.kerubistan.kroki.collections.set

import io.github.kerubistan.kroki.collections.common.AbstractImmutableCollection

abstract class AbstractImmutableSet<T> : AbstractImmutableCollection<T>(), Set<T> {
	override fun toString(): String =
		this.joinToString(prefix = "{", postfix = "}", separator = ",") { it.toString() }

	override fun hashCode(): Int = this.sumOf { it.hashCode() }

	override fun equals(other: Any?): Boolean =
		when {
			other is Set<*> -> other.size == this.size && this.containsAll(other)
			else -> false
		}
}