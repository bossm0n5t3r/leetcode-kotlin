package me.bossm0n5t3r.leetcode.minimumaveragedifference

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MinimumAverageDifferenceTest {
    private val sut = MinimumAverageDifference.Solution()

    private class TestData(val nums: IntArray, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(TestData(intArrayOf(2, 5, 3, 9, 5, 3), 3), TestData(intArrayOf(0), 0))

        for (testData in testDataList) {
            assertEquals(testData.result, sut.minimumAverageDifference(testData.nums))
        }
    }
}
