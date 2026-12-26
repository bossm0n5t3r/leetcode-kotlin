package me.bossm0n5t3r.leetcode.leafsimilartrees

import me.bossm0n5t3r.leetcode.utils.TreeNode
import me.bossm0n5t3r.leetcode.utils.TreeNodeUtil
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class LeafSimilarTreesTest {
    private val sut = LeafSimilarTrees.Solution()

    private class TestData(val root1: TreeNode?, val root2: TreeNode?, val result: Boolean)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(
                    TreeNodeUtil.generateTreeNodeOrNull(
                        listOf(3, 5, 1, 6, 2, 9, 8, null, null, 7, 4),
                    ),
                    TreeNodeUtil.generateTreeNodeOrNull(
                        listOf(3, 5, 1, 6, 7, 4, 2, null, null, null, null, null, null, 9, 8),
                    ),
                    true,
                ),
                TestData(
                    TreeNodeUtil.generateTreeNodeOrNull(listOf(1, 2, 3)),
                    TreeNodeUtil.generateTreeNodeOrNull(listOf(1, 3, 2)),
                    false,
                ),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.leafSimilar(testData.root1, testData.root2),
            )
        }
    }
}
