package io.github.kerubistan.kroki.collections.set

import org.junit.jupiter.api.Assertions.*
import kotlin.test.Test

class ImmutableSetBuilderTest {
	@Test
	fun testSingle() {
		val set = buildSet {
			add("A")
		}
		assertEquals(1, set.size)
		assertTrue { set.contains("A") }
		assertFalse { set.contains("B") }
	}

	@Test
	fun testEmpty() {
		val set = buildSet<String> {
		}
		assertEquals(0, set.size)
		assertFalse { set.contains("A") }
	}

}