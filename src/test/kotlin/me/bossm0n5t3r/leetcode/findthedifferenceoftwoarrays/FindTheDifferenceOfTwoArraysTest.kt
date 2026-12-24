package me.bossm0n5t3r.leetcode.findthedifferenceoftwoarrays

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FindTheDifferenceOfTwoArraysTest {
    private val sut = FindTheDifferenceOfTwoArrays.Solution()

    private class TestData(val nums1: IntArray, val nums2: IntArray, val result: List<List<Int>>)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(
                    intArrayOf(1, 2, 3),
                    intArrayOf(2, 4, 6),
                    listOf(listOf(1, 3), listOf(4, 6)),
                ),
                TestData(
                    intArrayOf(1, 2, 3, 3),
                    intArrayOf(1, 1, 2, 2),
                    listOf(listOf(3), emptyList()),
                ),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.findDifference(testData.nums1, testData.nums2),
            )
        }
    }
}
