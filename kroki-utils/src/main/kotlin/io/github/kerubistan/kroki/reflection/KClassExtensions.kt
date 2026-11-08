package io.github.kerubistan.kroki.reflection

import java.math.BigDecimal
import java.math.BigInteger
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.UUID
import kotlin.reflect.KClass
import kotlin.reflect.KMutableProperty
import kotlin.reflect.KProperty
import kotlin.reflect.KType

/**
 * Checks if a class is an enum class.
 */
val KClass<*>.isEnum
	get() : Boolean = this.supertypes.any {
				it.classifier == Enum::class
			}

/**
 * Checks if a class is comparable.
 */
val KClass<*>.isComparable
	get() : Boolean = this.supertypes.any {
		it.classifier == Comparable::class
	}

val knownImmutables = setOf(
	String::class,
	Boolean::class,
	Int::class,
	Long::class,
	Char::class,
	Byte::class,
	Short::class,
	Float::class,
	Double::class,
	BigDecimal::class,
	BigInteger::class,
	UUID::class,
	Instant::class,
	LocalDate::class,
	LocalDateTime::class,
	LocalTime::class,
	)

val KType.isImmutable : Boolean
	get() {
		val cl = this.classifier
		return when(cl) {
			is KClass<*> -> cl.isImmutable
			else -> false
		}
	}

val KClass<*>.isImmutable
	get() : Boolean = isFinal && when {
		isData ->
			members.none { it is KMutableProperty<*> } &&
					members.filterIsInstance<KProperty<*>>().all { it.isFinal && it.returnType.isImmutable }
		isEnum -> true
		this in knownImmutables -> true
		else -> false
	}