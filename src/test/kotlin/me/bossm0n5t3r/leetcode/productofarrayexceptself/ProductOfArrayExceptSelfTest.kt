package me.bossm0n5t3r.leetcode.productofarrayexceptself

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ProductOfArrayExceptSelfTest {
    private val sut = ProductOfArrayExceptSelf.Solution()

    private class TestData(val nums: IntArray, val result: IntArray)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(intArrayOf(1, 2, 3, 4), intArrayOf(24, 12, 8, 6)),
                TestData(
                    intArrayOf(-1, 1, 0, -3, 3),
                    intArrayOf(0, 0, 9, 0, 0),
                ),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result.toList(),
                sut.productExceptSelf(testData.nums).toList(),
            )
        }
    }
}
