package me.bossm0n5t3r.leetcode.greatestcommondivisorofstrings

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class GreatestCommonDivisorOfStringsTest {
    private val sut = GreatestCommonDivisorOfStrings.Solution()

    private class TestData(val str1: String, val str2: String, val result: String)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("ABCABC", "ABC", "ABC"),
                TestData("ABABAB", "ABAB", "AB"),
                TestData("LEET", "CODE", ""),
                TestData("AAAAAB", "AAA", ""),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.gcdOfStrings(testData.str1, testData.str2),
            )
        }
    }
}
