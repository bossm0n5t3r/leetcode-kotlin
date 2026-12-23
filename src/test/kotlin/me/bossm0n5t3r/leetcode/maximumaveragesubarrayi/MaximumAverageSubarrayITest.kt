package me.bossm0n5t3r.leetcode.maximumaveragesubarrayi

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MaximumAverageSubarrayITest {
    private val sut = MaximumAverageSubarrayI.Solution()

    private class TestData(val nums: IntArray, val k: Int, val result: Double)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 12, -5, -6, 50, 3), 4, 12.75),
                TestData(intArrayOf(5), 1, 5.0),
                TestData(intArrayOf(0, 1, 1, 3, 3), 4, 2.0),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.findMaxAverage(testData.nums, testData.k),
            )
        }
    }
}
