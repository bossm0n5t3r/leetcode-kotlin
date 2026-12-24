package me.bossm0n5t3r.leetcode.removingstarsfromastring

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class RemovingStarsFromAStringTest {
    private val sut = RemovingStarsFromAString.Solution()

    private class TestData(val s: String, val result: String)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("leet**cod*e", "lecoe"),
                TestData("erase*****", ""),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.removeStars(testData.s),
            )
        }
    }
}
