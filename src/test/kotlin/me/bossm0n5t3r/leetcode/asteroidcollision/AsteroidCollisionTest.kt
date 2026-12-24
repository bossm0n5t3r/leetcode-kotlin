package me.bossm0n5t3r.leetcode.asteroidcollision

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class AsteroidCollisionTest {
    private val sut = AsteroidCollision.Solution()

    private class TestData(val asteroids: IntArray, val result: IntArray)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(5, 10, -5), intArrayOf(5, 10)),
                TestData(intArrayOf(8, -8), intArrayOf()),
                TestData(intArrayOf(10, 2, -5), intArrayOf(10)),
                TestData(intArrayOf(3, 5, -6, 2, -1, 4), intArrayOf(-6, 2, 4)),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result.toList(),
                sut.asteroidCollision(testData.asteroids).toList(),
            )
        }
    }
}
