package io.github.kerubistan.kroki.collections.set

import io.github.kerubistan.kroki.collections.immutableSetOf
import io.github.kerubistan.kroki.collections.plus
import io.github.kerubistan.kroki.collections.set.ImmutableEnumSet.Companion.getBit
import io.github.kerubistan.kroki.collections.set.ImmutableEnumSet.Companion.setBit
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ImmutableEnumSetTest {

	enum class TestEnum0 {
	}

	enum class TestEnum1 {
		VAL0,
	}

	enum class TestEnum8 {
		VAL0,
		VAL1,
		VAL2,
		VAL3,
		VAL4,
		VAL5,
		VAL6,
		VAL7,
	}

	enum class TestEnum32 {
		VAL0,
		VAL1,
		VAL2,
		VAL3,
		VAL4,
		VAL5,
		VAL6,
		VAL7,
		VAL8,
		VAL9,
		VAL10,
		VAL11,
		VAL12,
		VAL13,
		VAL14,
		VAL15,
		VAL16,
		VAL17,
		VAL18,
		VAL19,
		VAL20,
		VAL21,
		VAL22,
		VAL23,
		VAL24,
		VAL25,
		VAL26,
		VAL27,
		VAL28,
		VAL29,
		VAL30,
		VAL31,
	}

	enum class TestEnum130 {
		VAL0,
		VAL1,
		VAL2,
		VAL3,
		VAL4,
		VAL5,
		VAL6,
		VAL7,
		VAL8,
		VAL9,
		VAL10,
		VAL11,
		VAL12,
		VAL13,
		VAL14,
		VAL15,
		VAL16,
		VAL17,
		VAL18,
		VAL19,
		VAL20,
		VAL21,
		VAL22,
		VAL23,
		VAL24,
		VAL25,
		VAL26,
		VAL27,
		VAL28,
		VAL29,
		VAL30,
		VAL31,
		VAL32,
		VAL33,
		VAL34,
		VAL35,
		VAL36,
		VAL37,
		VAL38,
		VAL39,
		VAL40,
		VAL41,
		VAL42,
		VAL43,
		VAL44,
		VAL45,
		VAL46,
		VAL47,
		VAL48,
		VAL49,
		VAL50,
		VAL51,
		VAL52,
		VAL53,
		VAL54,
		VAL55,
		VAL56,
		VAL57,
		VAL58,
		VAL59,
		VAL60,
		VAL61,
		VAL62,
		VAL63,
		VAL64,
		VAL65,
		VAL66,
		VAL67,
		VAL68,
		VAL69,
		VAL70,
		VAL71,
		VAL72,
		VAL73,
		VAL74,
		VAL75,
		VAL76,
		VAL77,
		VAL78,
		VAL79,
		VAL80,
		VAL81,
		VAL82,
		VAL83,
		VAL84,
		VAL85,
		VAL86,
		VAL87,
		VAL88,
		VAL89,
		VAL90,
		VAL91,
		VAL92,
		VAL93,
		VAL94,
		VAL95,
		VAL96,
		VAL97,
		VAL98,
		VAL99,
		VAL100,
		VAL101,
		VAL102,
		VAL103,
		VAL104,
		VAL105,
		VAL106,
		VAL107,
		VAL108,
		VAL109,
		VAL110,
		VAL111,
		VAL112,
		VAL113,
		VAL114,
		VAL115,
		VAL116,
		VAL117,
		VAL118,
		VAL119,
		VAL120,
		VAL121,
		VAL122,
		VAL123,
		VAL124,
		VAL125,
		VAL126,
		VAL127,
		VAL128,
		VAL129,
		VAL130,
	}

	@Test
	fun getSize() {
		assertEquals(
			3,
			ImmutableEnumSet<TestEnum8>(TestEnum8.VAL1, TestEnum8.VAL2, TestEnum8.VAL5).size
		)
		assertEquals(2, ImmutableEnumSet<TestEnum8>(TestEnum8.VAL1, TestEnum8.VAL5).size)
	}

	@Test
	fun isEmpty() {
		assertFalse {
			ImmutableEnumSet<TestEnum8>(TestEnum8.VAL1, TestEnum8.VAL2, TestEnum8.VAL5).isEmpty()
		}
	}

	@Test
	fun contains() {
		assertTrue {
			ImmutableEnumSet(TestEnum8.VAL5, TestEnum8.VAL4).contains(TestEnum8.VAL4)
		}
		assertFalse {
			ImmutableEnumSet(TestEnum8.VAL5, TestEnum8.VAL4).contains(TestEnum8.VAL3)
		}
	}

	@Test
	fun setBit() {
		assertEquals(1, 0.setBit(0))
		assertEquals(2, 0.setBit(1))
		assertEquals(3, 1.setBit(1))
		for (bit in 0..ImmutableEnumSet.Companion.INT_SIZE.minus(1)) {
			for (testBit in 0..ImmutableEnumSet.Companion.INT_SIZE.minus(1)) {
				if (testBit == bit) {
					assertTrue { 0.setBit(bit).getBit(testBit) }
				} else {
					assertFalse("set bit $bit, read bit $testBit") { 0.setBit(bit).getBit(testBit) }
				}

			}
		}
	}

	@Test
	fun iterator() {
		ImmutableEnumSet(TestEnum130.VAL130, TestEnum130.VAL110).iterator().let {
			assertTrue { it.hasNext() }
			assertNotNull(it.next())
			assertTrue { it.hasNext() }
			assertNotNull(it.next())
			assertFalse { it.hasNext() }
		}
	}

	@Test
	fun containsAll() {
	}

	@Test
	fun plus () {
		val set = immutableSetOf("A", "B", "C") + immutableSetOf("D", "E", "F")
	}

}