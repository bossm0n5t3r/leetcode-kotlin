package me.bossm0n5t3r.leetcode.findthehighestaltitude

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FindTheHighestAltitudeTest {
    private val sut = FindTheHighestAltitude.Solution()

    private class TestData(val gain: IntArray, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(-5, 1, 5, 0, -7), 1),
                TestData(intArrayOf(-4, -3, -2, -1, 4, 3, 2), 0),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.largestAltitude(testData.gain),
            )
        }
    }
}
