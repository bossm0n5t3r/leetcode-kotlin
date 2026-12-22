package me.bossm0n5t3r.leetcode.movezeroes

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MoveZeroesTest {
    private val sut = MoveZeroes.Solution()

    private class TestData(val nums: IntArray, val result: IntArray)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(0, 1, 0, 3, 12), intArrayOf(1, 3, 12, 0, 0)),
                TestData(intArrayOf(0), intArrayOf(0)),
            )

        for (testData in testDataList) {
            sut.moveZeroes(testData.nums)
            assertEquals(
                testData.result.toList(),
                testData.nums.toList(),
            )
        }
    }
}
