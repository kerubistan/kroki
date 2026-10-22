package io.github.kerubistan.kroki.collections.list

import io.github.kerubistan.kroki.collections.common.AbstractImmutableCollection
import io.github.kerubistan.kroki.collections.listHashCode
import java.util.Spliterator

abstract class AbstractImmutableList<T> : AbstractImmutableCollection<T>(), List<T> {

	override fun containsAll(elements: Collection<T>): Boolean = elements.all { this.contains(it) }

	private val hashCode by lazy { listHashCode(this) }

	override fun hashCode(): Int = hashCode

	override fun spliterator(): Spliterator<T?> {
		TODO("not implemented")
	}

}