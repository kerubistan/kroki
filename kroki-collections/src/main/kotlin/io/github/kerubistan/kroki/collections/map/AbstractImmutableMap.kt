package io.github.kerubistan.kroki.collections.map

import io.github.kerubistan.kroki.delegates.weak

abstract class AbstractImmutableMap<K, V> : Map<K, V> {

	private val weakString by weak {
		buildString {
			append('{')
			var first = true
			forEach { key, value ->
				if (!first) {
					append(',')
					append(' ')
				} else {
					first = false
				}
				append(key)
				append('=')
				append(value)
			}
			append('}')
		}
	}

	override fun toString(): String = weakString

}