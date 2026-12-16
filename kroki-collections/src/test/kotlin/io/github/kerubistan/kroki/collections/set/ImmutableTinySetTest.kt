package io.github.kerubistan.kroki.collections.set

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ImmutableTinySetTest {
	@Test
	fun getSize() {
		assertEquals(2, ImmutableTinySet("A", "B").size)
	}

	@Test
	fun isEmpty() {
		assertFalse { ImmutableTinySet("A", "B").isEmpty() }
	}

	@Test
	fun contains() {
		assertFalse { "C" in ImmutableTinySet("A", "B") }
		assertFalse { "" in ImmutableTinySet("A", "B") }
		assertTrue { "A" in ImmutableTinySet("A", "B") }
		assertTrue { "B" in ImmutableTinySet("A", "B") }
	}

	@Test
	fun iterator() {
		val set = ImmutableTinySet("A", "B")
		val iterator = set.iterator()

		assertTrue { iterator.hasNext() }
		assertTrue { iterator.next() == "A"}
		assertTrue { iterator.hasNext() }
		assertTrue { iterator.next() == "B"}
		assertFalse { iterator.hasNext() }
		assertThrows(IndexOutOfBoundsException::class.java) { iterator.next() }
	}

}