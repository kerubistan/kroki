package io.github.kerubistan.kroki.collections.list

import io.github.kerubistan.kroki.collections.common.AbstractImmutableCollection
import io.github.kerubistan.kroki.collections.listHashCode
import io.github.kerubistan.kroki.delegates.weak
import java.util.Spliterator

abstract class AbstractImmutableList<T> : AbstractImmutableCollection<T>(), List<T> {

	private val stringValue by weak {
		buildString {
			append('[')
			this@AbstractImmutableList.forEachIndexed { index, item ->
				if (index > 0) {
					append(',')
				}
				append(item)
			}
			append(']')
		}
	}

	override fun toString(): String {
		return stringValue
	}

	override fun containsAll(elements: Collection<T>): Boolean = elements.all { this.contains(it) }

	private val hashCode by lazy { listHashCode(this) }

	override fun hashCode(): Int = hashCode

	override fun spliterator(): Spliterator<T?> {
		TODO("not implemented")
	}

	override fun equals(other: Any?): Boolean {
		return super.equals(other)
	}
}