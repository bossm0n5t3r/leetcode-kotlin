package me.bossm0n5t3r.leetcode.canplaceflowers

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CanPlaceFlowersTest {
    private val sut = CanPlaceFlowers.Solution()

    private class TestData(val flowerbed: IntArray, val n: Int, val result: Boolean)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 0, 0, 0, 1), 1, true),
                TestData(intArrayOf(1, 0, 0, 0, 1), 2, false),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.canPlaceFlowers(testData.flowerbed, testData.n),
            )
        }
    }
}
