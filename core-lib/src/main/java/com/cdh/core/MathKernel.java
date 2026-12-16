package com.cdh.core;

public final class MathKernel {
    private MathKernel() {}

    public static double factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative input: " + n);
        }
        double result = 1.0;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static String runtimeSignature() {
        return "Java Kernel + Kotlin Engine";
    }
}
