package me.bossm0n5t3r.leetcode.maxconsecutiveonesiii

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MaxConsecutiveOnesIIITest {
    private val sut = MaxConsecutiveOnesIII.Solution()

    private class TestData(val nums: IntArray, val k: Int, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(
                    intArrayOf(1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0),
                    2,
                    6,
                ),
                TestData(
                    intArrayOf(0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1),
                    3,
                    10,
                ),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.longestOnes(testData.nums, testData.k),
            )
        }
    }
}
