package me.bossm0n5t3r.leetcode.containerwithmostwater

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ContainerWithMostWaterTest {
    private val sut = ContainerWithMostWater.Solution()

    private class TestData(val height: IntArray, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 8, 6, 2, 5, 4, 8, 3, 7), 49),
                TestData(intArrayOf(1, 1), 1),
                TestData(intArrayOf(1, 2, 1), 2),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.maxArea(testData.height),
            )
        }
    }
}
