package io.github.kerubistan.kroki.collections.set

class ImmutableTinySetIterator<T>(val first: T, val second : T) : Iterator<T> {

	private var idx : Byte = 0

	override fun next(): T = when (idx++) {
		0.toByte() -> first
		1.toByte() -> second
		else -> throw IndexOutOfBoundsException()
	}

	override fun hasNext(): Boolean = idx < 2
}