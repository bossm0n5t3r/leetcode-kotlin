package me.bossm0n5t3r.leetcode.maxnumberofksumpairs

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MaxNumberOfKSumPairsTest {
    private val sut = MaxNumberOfKSumPairs.Solution()

    private class TestData(val nums: IntArray, val k: Int, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 2, 3, 4), 5, 2),
                TestData(intArrayOf(3, 1, 3, 4, 3), 6, 1),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.maxOperations(testData.nums, testData.k),
            )
        }
    }
}
