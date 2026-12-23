package me.bossm0n5t3r.leetcode.longestsubarrayof1safterdeletingoneelement

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class LongestSubarrayOf1SAfterDeletingOneElementTest {
    private val sut = LongestSubarrayOf1SAfterDeletingOneElement.Solution()

    private class TestData(val nums: IntArray, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 1, 0, 1), 3),
                TestData(intArrayOf(0, 1, 1, 1, 0, 1, 1, 0, 1), 5),
                TestData(intArrayOf(1, 1, 1), 2),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.longestSubarray(testData.nums),
            )
        }
    }
}
