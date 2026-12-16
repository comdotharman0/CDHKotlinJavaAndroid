package com.cdh.core

class ComputeEngine {
    private var stepCount: Int = 0

    fun nextComputation(): String {
        stepCount += 1
        val fact = MathKernel.factorial(stepCount.coerceAtMost(20))
        return "Step $stepCount | ${stepCount}! = ${fact.toLong()} (${MathKernel.runtimeSignature()})"
    }

    fun reset(): String {
        stepCount = 0
        return "Engine reset. Tap Compute to start."
    }
}
