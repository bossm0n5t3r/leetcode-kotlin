package me.bossm0n5t3r.leetcode.increasingtripletsubsequence

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class IncreasingTripletSubsequenceTest {
    private val sut = IncreasingTripletSubsequence.Solution()

    private class TestData(val nums: IntArray, val result: Boolean)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 2, 3, 4, 5), true),
                TestData(intArrayOf(5, 4, 3, 2, 1), false),
                TestData(intArrayOf(2, 1, 5, 0, 4, 6), true),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.increasingTriplet(testData.nums),
            )
        }
    }
}
