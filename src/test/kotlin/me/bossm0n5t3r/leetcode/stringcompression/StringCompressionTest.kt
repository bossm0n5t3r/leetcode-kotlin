package me.bossm0n5t3r.leetcode.stringcompression

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class StringCompressionTest {
    private val sut = StringCompression.Solution()

    private class TestData(
        val chars: CharArray,
        val modifiedChars: CharArray,
        val result: Int,
    )

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("aabbccc".toCharArray(), "a2b2c3".toCharArray(), 6),
                TestData("a".toCharArray(), "a".toCharArray(), 1),
                TestData("abbbbbbbbbbbb".toCharArray(), "ab12".toCharArray(), 4),
                TestData(("a".repeat(100) + "b").toCharArray(), "a100b".toCharArray(), 5),
            )

        for (testData in testDataList) {
            assertEquals(testData.result, sut.compress(testData.chars))
            assertThat(testData.chars.take(testData.modifiedChars.size).toCharArray())
                .containsExactly(*testData.modifiedChars)
        }
    }
}
