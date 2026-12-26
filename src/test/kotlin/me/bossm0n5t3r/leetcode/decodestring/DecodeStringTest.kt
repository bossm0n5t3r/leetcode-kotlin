package me.bossm0n5t3r.leetcode.decodestring

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class DecodeStringTest {
    private val sut = DecodeString.Solution()

    private class TestData(val s: String, val result: String)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("3[a]2[bc]", "aaabcbc"),
                TestData("3[a2[c]]", "accaccacc"),
                TestData("2[abc]3[cd]ef", "abcabccdcdcdef"),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.decodeString(testData.s),
            )
        }
    }
}
