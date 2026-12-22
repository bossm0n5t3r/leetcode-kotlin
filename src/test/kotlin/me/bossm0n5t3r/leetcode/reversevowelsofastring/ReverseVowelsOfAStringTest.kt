package me.bossm0n5t3r.leetcode.reversevowelsofastring

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ReverseVowelsOfAStringTest {
    private val sut = ReverseVowelsOfAString.Solution()

    private class TestData(val s: String, val result: String)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("hello", "holle"),
                TestData("leetcode", "leotcede"),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.reverseVowels(testData.s),
            )
        }
    }
}
