package me.bossm0n5t3r.leetcode.equalrowandcolumnpairs

import me.bossm0n5t3r.leetcode.utils.StringUtil.toArrayOfIntArray
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class EqualRowAndColumnPairsTest {
    private val sut = EqualRowAndColumnPairs.Solution()

    private class TestData(val grid: Array<IntArray>, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData("[[3,2,1],[1,7,6],[2,7,7]]".toArrayOfIntArray(), 1),
                TestData("[[3,1,2,2],[1,4,4,5],[2,4,2,2],[2,4,2,2]]".toArrayOfIntArray(), 3),
                TestData("[[3,1,2,2],[1,4,4,4],[2,4,2,2],[2,5,2,2]]".toArrayOfIntArray(), 3),
                TestData("[[13,13],[13,13]]".toArrayOfIntArray(), 4),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.equalPairs(testData.grid),
            )
        }
    }
}
