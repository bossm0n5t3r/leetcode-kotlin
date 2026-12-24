package me.bossm0n5t3r.leetcode.uniquenumberofoccurrences

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class UniqueNumberOfOccurrencesTest {
    private val sut = UniqueNumberOfOccurrences.Solution()

    private class TestData(val arr: IntArray, val result: Boolean)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 2, 2, 1, 1, 3), true),
                TestData(intArrayOf(1, 2), false),
                TestData(intArrayOf(-3, 0, 1, -3, 1, 1, 1, -3, 10, 0), true),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.uniqueOccurrences(testData.arr),
            )
        }
    }
}
