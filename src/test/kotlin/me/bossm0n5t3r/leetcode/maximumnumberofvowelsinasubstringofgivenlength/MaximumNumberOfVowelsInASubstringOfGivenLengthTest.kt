package me.bossm0n5t3r.leetcode.maximumnumberofvowelsinasubstringofgivenlength

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MaximumNumberOfVowelsInASubstringOfGivenLengthTest {
    private val sut = MaximumNumberOfVowelsInASubstringOfGivenLength.Solution()

    private class TestData(val s: String, val k: Int, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("abciiidef", 3, 3),
                TestData("aeiou", 2, 2),
                TestData("leetcode", 3, 2),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.maxVowels(testData.s, testData.k),
            )
        }
    }
}
