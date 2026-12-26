package me.bossm0n5t3r.leetcode.pathsumiii

import me.bossm0n5t3r.leetcode.utils.TreeNode
import me.bossm0n5t3r.leetcode.utils.TreeNodeUtil
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class PathSumIIITest {
    private val sut = PathSumIII.Solution()

    private class TestData(val root: TreeNode?, val targetSum: Int, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(
                    TreeNodeUtil.generateTreeNodeOrNull(
                        listOf(10, 5, -3, 3, 2, null, 11, 3, -2, null, 1),
                    ),
                    8,
                    3,
                ),
                TestData(
                    TreeNodeUtil.generateTreeNodeOrNull(
                        listOf(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1),
                    ),
                    22,
                    3,
                ),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.pathSum(testData.root, testData.targetSum),
            )
        }
    }
}
