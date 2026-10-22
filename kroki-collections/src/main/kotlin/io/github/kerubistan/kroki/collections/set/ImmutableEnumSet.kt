package io.github.kerubistan.kroki.collections.set

import io.github.kerubistan.kroki.collections.list.ImmutableArrayList

class ImmutableEnumSet<T : Enum<*>>(vararg items: T) : AbstractImmutableSet<T>() {

	private val bits: IntArray
	private val setSize : Int
	private val enumValues by lazy {
		ImmutableArrayList(items)
	}

	companion object {
		internal const val INT_SIZE: Int = 32
		internal fun Int.setBit(index: Int): Int {
			val mask = 1 shl index
			return this or mask
		}

		internal fun Int.getBit(index: Int): Boolean = this.and(1 shl index) != 0
	}

	init {
		items.first()
		// I may not want to have this check here as this class is internal and should
		// only be used through setOf and buildSet, so the check should finally be implemented there
		require(items.isNotEmpty()) {
			"ImmutableEnumSet doesn't handle empty sets"
		}
		items.first().declaringJavaClass.kotlin
		bits = IntArray((items.maxOf { it.ordinal } / INT_SIZE) + 1)
		items.forEach {
			val address = it.ordinal / INT_SIZE
			bits[address] = bits[address].setBit(it.ordinal % INT_SIZE)
		}
		setSize = items.size
	}

	override val size: Int = setSize

	override fun isEmpty(): Boolean = false

	override fun contains(element: T): Boolean {
		val index = element.ordinal
		return bits[index / INT_SIZE].getBit(index % INT_SIZE)
	}

	override fun iterator(): Iterator<T> = enumValues.iterator()


	override fun equals(other: Any?): Boolean {
		when {
			other !is ImmutableEnumSet<*> -> {}
			other is Set<*> -> TODO()
			else -> false
		}
		TODO()
	}
}