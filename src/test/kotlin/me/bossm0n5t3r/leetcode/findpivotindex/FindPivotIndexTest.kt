package me.bossm0n5t3r.leetcode.findpivotindex

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FindPivotIndexTest {
    private val sut = FindPivotIndex.Solution()

    private class TestData(val nums: IntArray, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 7, 3, 6, 5, 6), 3),
                TestData(intArrayOf(1, 2, 3), -1),
                TestData(intArrayOf(2, 1, -1), 0),
                TestData(intArrayOf(-1, -1, 0, 1, 1, 0), 5),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.pivotIndex(testData.nums),
            )
        }
    }
}
