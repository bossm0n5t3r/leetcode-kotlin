package me.bossm0n5t3r.leetcode.maximumdepthofbinarytree

import me.bossm0n5t3r.leetcode.utils.TreeNode
import me.bossm0n5t3r.leetcode.utils.TreeNodeUtil
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MaximumDepthOfBinaryTreeTest {
    private val sut = MaximumDepthOfBinaryTree.Solution()

    private class TestData(val root: TreeNode?, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(
                    TreeNodeUtil.generateTreeNodeOrNull(listOf(3, 9, 20, null, null, 15, 7)),
                    3,
                ),
                TestData(TreeNodeUtil.generateTreeNodeOrNull(listOf(1, null, 2)), 2),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.maxDepth(testData.root),
            )
        }
    }
}
