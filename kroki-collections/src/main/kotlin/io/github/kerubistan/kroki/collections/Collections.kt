package io.github.kerubistan.kroki.collections

import io.github.kerubistan.kroki.collections.list.ImmutableArrayList
import io.github.kerubistan.kroki.collections.list.ImmutableListBuilder
import io.github.kerubistan.kroki.collections.list.ImmutableTinyList
import io.github.kerubistan.kroki.collections.map.ImmutableHashMapBuilder
import io.github.kerubistan.kroki.collections.set.ImmutableEnumSet
import io.github.kerubistan.kroki.collections.set.ImmutableHashOrderedSet
import io.github.kerubistan.kroki.collections.set.ImmutableOrderedSet
import io.github.kerubistan.kroki.collections.set.ImmutableSetBuilder
import io.github.kerubistan.kroki.reflection.isComparable
import io.github.kerubistan.kroki.reflection.isEnum

const val EMPTY = 0
const val SINGLE = 1
const val TINY = 2

fun <T : Any> immutableListOf(vararg items: T): List<T> =
	when (items.size) {
		EMPTY -> emptyList()
		SINGLE -> listOf(items.single())
		TINY -> ImmutableTinyList(items[0], items[1])
		else -> ImmutableArrayList(items)
	}

inline fun <reified T : Any> List<T>.toImmutableList(): List<T> = when {
	this is ImmutableArrayList<*> -> this
	this.isEmpty() -> emptyList()
	this.size == 1 -> listOf(first())
	else -> immutableListOf(*(this.toTypedArray()))
}

internal fun <T> listHashCode(list: List<T>): Int {
	var hashCode = 1
	list.forEach { hashCode = (hashCode * 31) + it.hashCode() }
	return hashCode
}

fun <T : Comparable<T>> List<T>.immutableSorted(): List<T> =
	when (this) {
		is ImmutableArrayList -> this.sortedToImmutable()
		else -> this.sorted()
	}

inline fun <reified T : Any> buildList(builder: ImmutableListBuilder<T>.() -> Unit) : List<T> {
	val listBuilder = ImmutableListBuilder<T>()
	listBuilder.apply(builder)
	return listBuilder.build()
}

fun <K, V> immutableMapOf(): Map<K, V> = emptyMap()

fun <K, V : Any> immutableMapOf(vararg pairs: Pair<K, V>): Map<K, V> =
	buildImmutableMap {
		pairs.forEach { put(it) }
	}

inline fun <K, V : Any> buildImmutableMap(fn: ImmutableHashMapBuilder<K, V>.() -> Unit): Map<K, V> =
	ImmutableHashMapBuilder<K, V>().apply(fn).build()

fun <T> immutableSetOf(vararg items: T): Set<T> = when (items.size) {
	EMPTY -> emptySet<T>()
	SINGLE -> setOf(items.single())
	else -> {
		val types = items.mapNotNull { it?.javaClass?.kotlin }.distinct() // this is likely too slow
		when (types.size) {
			1 -> when {
				(types.single().isEnum) -> {
					ImmutableEnumSet(*(items as Array<Enum<*>>)) as Set<T>
				}
				(types.single().isComparable) -> {
					ImmutableOrderedSet(*(items as Array<Comparable<Any>>)) as Set<T>
				}
				else -> ImmutableHashOrderedSet(items) as Set<T>
			}

			else -> ImmutableHashOrderedSet(items) as Set<T>
		}
	}
}

fun <T> buildImmutableSet( builder : ImmutableSetBuilder<T>.() -> Unit ) : Set<T> =
	ImmutableSetBuilder<T>().apply { builder() }.build()

fun <T> Set<T>.toImmutableSet(): Set<T> = when(this) {
	is ImmutableEnumSet -> this
	else -> when(this.size) {
		EMPTY -> emptySet()
		SINGLE -> setOf(this.single())
		else -> TODO()
	}
}
