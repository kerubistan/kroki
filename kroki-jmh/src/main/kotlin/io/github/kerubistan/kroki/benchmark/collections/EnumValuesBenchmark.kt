package io.github.kerubistan.kroki.benchmark.collections

import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.infra.Blackhole

open class EnumValuesBenchmark {

	enum class Enum1 {
		VAL1
	}

	enum class Enum2 {
		VAL1, VAL2
	}

	enum class Enum4 {
		VAL1, VAL2, VAL3, VAL4
	}

	enum class Enum32 {
		VAL1, VAL2, VAL3, VAL4, VAL5, VAL6, VAL7, VAL8, VAL9, VAL10, VAL11, VAL12, VAL13, VAL14, VAL15, VAL16, VAL17, VAL18, VAL19, VAL20, VAL21, VAL22, VAL23, VAL24, VAL25, VAL26, VAL27, VAL28, VAL29, VAL30, VAL31, VAL32
	}

	@Benchmark
	fun enumValuesWithEnum1(hole: Blackhole) {
		hole.consume(enumValues<Enum1>())
	}

	@Benchmark
	fun enum1Values(hole: Blackhole) {
		hole.consume(Enum1.values())
	}

	@Benchmark
	fun enumValuesWithEnum2(hole: Blackhole) {
		hole.consume(enumValues<Enum2>())
	}

	@Benchmark
	fun enum2Values(hole: Blackhole) {
		hole.consume(Enum2.values())
	}

	@Benchmark
	fun enumValuesWithEnum4(hole: Blackhole) {
		hole.consume(enumValues<Enum4>())
	}

	@Benchmark
	fun enum4Values(hole: Blackhole) {
		hole.consume(Enum4.values())
	}

	@Benchmark
	fun enumValuesWithEnum32(hole: Blackhole) {
		hole.consume(enumValues<Enum32>())
	}

	@Benchmark
	fun enum32Values(hole: Blackhole) {
		hole.consume(Enum32.values())
	}

}