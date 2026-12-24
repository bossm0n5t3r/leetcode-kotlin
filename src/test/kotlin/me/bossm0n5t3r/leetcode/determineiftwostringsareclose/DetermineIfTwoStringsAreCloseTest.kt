package me.bossm0n5t3r.leetcode.determineiftwostringsareclose

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class DetermineIfTwoStringsAreCloseTest {
    private val sut = DetermineIfTwoStringsAreClose.Solution()

    private class TestData(val word1: String, val word2: String, val result: Boolean)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("abc", "bca", true),
                TestData("a", "aa", false),
                TestData("cabbba", "abbccc", true),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.closeStrings(testData.word1, testData.word2),
            )
        }
    }
}
