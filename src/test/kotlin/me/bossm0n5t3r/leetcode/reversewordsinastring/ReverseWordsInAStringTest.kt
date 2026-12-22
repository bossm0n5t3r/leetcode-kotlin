package me.bossm0n5t3r.leetcode.reversewordsinastring

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ReverseWordsInAStringTest {
    private val sut = ReverseWordsInAString.Solution()

    private class TestData(val s: String, val result: String)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("the sky is blue", "blue is sky the"),
                TestData("  hello world  ", "world hello"),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.reverseWords(testData.s),
            )
        }
    }
}
