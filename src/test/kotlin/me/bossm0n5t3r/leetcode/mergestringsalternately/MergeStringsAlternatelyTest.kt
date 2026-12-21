package me.bossm0n5t3r.leetcode.mergestringsalternately

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MergeStringsAlternatelyTest {
    private val sut = MergeStringsAlternately.Solution()

    private class TestData(val word1: String, val word2: String, val result: String)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("abc", "pqr", "apbqcr"),
                TestData("ab", "pqrs", "apbqrs"),
                TestData("abcd", "pq", "apbqcd"),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.mergeAlternately(testData.word1, testData.word2),
            )
        }
    }
}
