package io.github.kerubistan.kroki.collections.list

/**
 * Implementation of an immutable list, internally based on an array.
 */
internal class ImmutableArrayList<T : Any>() : AbstractImmutableList<T>() {

	internal lateinit var items: Array<out T>

	internal constructor(array: Array<out T>) : this() {
		this.items = array
	}

	companion object {
		fun <T : Any> of(vararg items: T): List<T> = ImmutableArrayList(items)
	}

	override val size: Int
		get() = items.size

	override fun get(index: Int): T {
		try {
			return items[index]
		} catch (aiob: ArrayIndexOutOfBoundsException) {
			throw IllegalArgumentException("size is ${items.size}, requested index is $index", aiob)
		}
	}

	override fun isEmpty(): Boolean = size == 0

	internal class ImmutableArrayListIterator<out T : Any>(private val items: Array<T>) : ListIterator<T> {
		private var index = 0

		constructor(items: Array<T>, index: Int) : this(items) {
			check(index > 0) { "Index must be greater than zero" }
			check(index < items.size) { "Index must be less than the size of the array" }
			this.index = index
		}

		override fun hasNext(): Boolean = items.size > index
		override fun hasPrevious(): Boolean = index > 0

		override fun next(): T {
			try {
				val returnValue = items[index]
				index += 1
				return returnValue
			} catch (aie: ArrayIndexOutOfBoundsException) {
				throw IllegalArgumentException("no more items left", aie)
			}
		}

		override fun nextIndex(): Int = index + 1

		override fun previous(): T {
			require(index > 0) { "No previous item before the start of the list" }
			return items[--index]
		}


		override fun previousIndex(): Int = index - 1
	}

	override fun iterator(): Iterator<T> = ImmutableArrayListIterator(this.items)

	override fun listIterator(): ListIterator<T> = ImmutableArrayListIterator(this.items)

	override fun listIterator(index: Int): ListIterator<T> = ImmutableArrayListIterator(this.items, index)

	override fun subList(fromIndex: Int, toIndex: Int): List<T> =
		when {
			toIndex == fromIndex -> emptyList()
			fromIndex == toIndex - 1 -> listOf(this.items[fromIndex])
			fromIndex == 0 && toIndex == size + 1 -> this
			else -> ImmutableSubArrayList(fromIndex, toIndex, this.items)
		}

	override fun lastIndexOf(element: T): Int = items.lastIndexOf(element)

	override fun indexOf(element: T): Int = items.indexOf(element)

	override fun containsAll(elements: Collection<T>): Boolean = elements.all(items::contains)

	override fun contains(element: T): Boolean = items.contains(element)

	override fun equals(other: Any?): Boolean {
		when (other) {
			is ImmutableArrayList<*> -> return this.items.contentEquals(other.items)
			is List<*> -> {
				if (this.size != other.size)
					return false
				this.items.forEachIndexed { index, item ->
					if (item != other[index]) {
						return false
					}
				}
				return true
			}

			else ->
				return false
		}
	}

	internal fun sortedToImmutable(): List<T> =
		ImmutableArrayList(
			this.items.clone().apply { sort() }
		)
}

