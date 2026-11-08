package io.github.kerubistan.kroki.reflection

import java.util.Date
import java.util.UUID
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class IsImmutableTest {
	@Test
	fun testWithKnownImmutables() {
		assertTrue { Int::class.isImmutable }
		assertTrue { Boolean::class.isImmutable }
		assertTrue { String::class.isImmutable }
		assertTrue { String::class.isImmutable }
	}

	@Test
	fun testWithDataClasses() {
		assertFalse {
			data class Foo(var name : String)
			Foo::class.isImmutable
		}
		assertFalse("java util Date is mutable") {
			data class Foo(val dob : Date)
			Foo::class.isImmutable
		}
		assertFalse("val and var mixed") {
			data class Foo(val id : UUID, var name : String)
			Foo::class.isImmutable
		}
	}

}