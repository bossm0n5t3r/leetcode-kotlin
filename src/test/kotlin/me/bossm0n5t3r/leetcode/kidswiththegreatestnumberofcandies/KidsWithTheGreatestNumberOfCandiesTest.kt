package me.bossm0n5t3r.leetcode.kidswiththegreatestnumberofcandies

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class KidsWithTheGreatestNumberOfCandiesTest {
    private val sut = KidsWithTheGreatestNumberOfCandies.Solution()

    private class TestData(val candies: IntArray, val extraCandies: Int, val result: List<Boolean>)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(2, 3, 5, 1, 3), 3, listOf(true, true, true, false, true)),
                TestData(intArrayOf(4, 2, 1, 1, 2), 1, listOf(true, false, false, false, false)),
                TestData(intArrayOf(12, 1, 12), 10, listOf(true, false, true)),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.kidsWithCandies(testData.candies, testData.extraCandies),
            )
        }
    }
}
