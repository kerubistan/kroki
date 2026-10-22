package io.github.kerubistan.kroki.benchmark.collections

import com.google.common.collect.ImmutableSet
import io.github.kerubistan.kroki.collections.immutableSetOf
import org.openjdk.jmh.annotations.Benchmark
import org.openjdk.jmh.annotations.Param
import org.openjdk.jmh.annotations.Scope
import org.openjdk.jmh.annotations.Setup
import org.openjdk.jmh.annotations.State
import org.openjdk.jmh.infra.Blackhole
import java.util.EnumSet

@State(Scope.Benchmark)
open class ImmutableSetBenchmark {

	@Param("kotlin", "guava", "java", "java-enumset", "immutableset")
	var type = "kotlin"

	enum class Instructions {
		LB,
		LH,
		LA,
		LW,
		LD,
		LBU,
		LHU,
		LWU,
		SB,
		SH,
		SW,
		SD,
		LI,
		LUI,
		AUIPC,
		MV
	}

	lateinit var set : Set<Instructions>

	@Setup
	fun setup() {
		val origin = buildSet {
			Instructions.entries.forEach { add(it) }
		} - Instructions.LWU
		set = when(type) {
			"kotlin" -> origin
			"java-enumset" -> EnumSet.copyOf(origin)
			"java" -> HashSet<Instructions>(origin)
			"guava" -> ImmutableSet.copyOf(origin)
			"immutableset" -> immutableSetOf<Instructions>(*origin.toTypedArray())
			else -> throw IllegalArgumentException("Unrecognized type: $type")
		}
	}

	@Benchmark
	fun containsAndMiss(hole : Blackhole) {
		hole.consume(set.contains(Instructions.LWU))
	}

	@Benchmark
	fun containsAndHit(hole : Blackhole) {
		hole.consume(set.contains(Instructions.LHU))
	}

	@Benchmark
	fun iterate(hole : Blackhole) {
		set.forEach { hole.consume(it) }
	}
}