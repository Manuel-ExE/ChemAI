package com.chemai.learn.chem

import java.math.BigInteger

/**
 * Exact rational number backed by [BigInteger].
 *
 * Port of the original ChemAI `Q()` helper and its `qadd/qsub/qmul/qdiv/qzero`
 * companions. Exact arithmetic is what lets the balancer produce integer
 * coefficients without floating-point drift.
 */
class Rational private constructor(val num: BigInteger, val den: BigInteger) {

    fun isZero(): Boolean = num.signum() == 0

    fun negate(): Rational = Rational(num.negate(), den)

    fun add(other: Rational): Rational =
        of(num * other.den + other.num * den, den * other.den)

    fun sub(other: Rational): Rational =
        of(num * other.den - other.num * den, den * other.den)

    fun mul(other: Rational): Rational =
        of(num * other.num, den * other.den)

    fun div(other: Rational): Rational {
        if (other.isZero()) throw ChemistryException("Division by zero")
        return of(num * other.den, den * other.num)
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Rational) return false
        return num == other.num && den == other.den
    }

    override fun hashCode(): Int = 31 * num.hashCode() + den.hashCode()

    override fun toString(): String = if (den == BigInteger.ONE) num.toString() else "$num/$den"

    companion object {
        val ZERO: Rational = Rational(BigInteger.ZERO, BigInteger.ONE)
        val ONE: Rational = Rational(BigInteger.ONE, BigInteger.ONE)

        fun of(n: BigInteger, d: BigInteger = BigInteger.ONE): Rational {
            var nn = n
            var dd = d
            if (dd.signum() < 0) {
                nn = nn.negate()
                dd = dd.negate()
            }
            if (nn.signum() == 0) return Rational(BigInteger.ZERO, BigInteger.ONE)
            val g = nn.abs().gcd(dd)
            return Rational(nn / g, dd / g)
        }

        fun of(value: Int): Rational = of(BigInteger.valueOf(value.toLong()))
    }
}
