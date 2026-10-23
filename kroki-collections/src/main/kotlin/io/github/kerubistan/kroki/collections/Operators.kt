package io.github.kerubistan.kroki.collections

import io.github.kerubistan.kroki.collections.set.ImmutableTinySet

inline operator fun <reified T> Set<T>.plus(other : Set<T>) : Set<T> = when {
	this.isEmpty() -> other
	other.isEmpty() -> this
	this.size == SINGLE && other.size == SINGLE -> ImmutableTinySet(this.first(), other.first())
	else -> buildImmutableSet {
		addAll(this@plus)
		addAll(other)
	}
}

operator fun <T> Set<T>.plus(other : T) : Set<T> = when {
	this.isEmpty() -> setOf<T>(other)
	this.size == SINGLE -> ImmutableTinySet<T>(this.first(), other)
	else -> buildImmutableSet {
		addAll(this@plus)
		add(other)
	}
}

operator fun <T> Set<T>.minus(other : Set<T>) : Set<T> = TODO()

operator fun <T> Set<T>.minus(other : T) : Set<T> = TODO()

operator fun <T> List<T>.plus(other : T) : List<*> = TODO()

operator fun <T> List<T>.plus(other : List<T>) : List<*> = TODO()
