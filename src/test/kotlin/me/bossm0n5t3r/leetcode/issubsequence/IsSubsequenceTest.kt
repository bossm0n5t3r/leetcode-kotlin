package me.bossm0n5t3r.leetcode.issubsequence

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class IsSubsequenceTest {
    private val sut = IsSubsequence.Solution()

    private class TestData(val s: String, val t: String, val result: Boolean)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("abc", "ahbgdc", true),
                TestData("axc", "ahbgdc", false),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.isSubsequence(testData.s, testData.t),
            )
        }
    }
}
