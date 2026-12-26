package me.bossm0n5t3r.leetcode.dota2senate

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Dota2SenateTest {
    private val sut = Dota2Senate.Solution()

    private class TestData(val senate: String, val result: String)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("RD", "Radiant"),
                TestData("RDD", "Dire"),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.predictPartyVictory(testData.senate),
            )
        }
    }
}
