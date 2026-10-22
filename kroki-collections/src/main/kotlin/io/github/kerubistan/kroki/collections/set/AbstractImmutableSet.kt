package io.github.kerubistan.kroki.collections.set

import io.github.kerubistan.kroki.collections.common.AbstractImmutableCollection

abstract class AbstractImmutableSet<T> : AbstractImmutableCollection<T>(), Set<T> {
	override fun toString(): String =
		this.joinToString(prefix = "{", postfix = "}", separator = ",") { it.toString() }

	override fun hashCode(): Int {
		TODO()
	}

}