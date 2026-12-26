package me.bossm0n5t3r.leetcode.countgoodnodesinbinarytree

import me.bossm0n5t3r.leetcode.utils.TreeNode
import me.bossm0n5t3r.leetcode.utils.TreeNodeUtil
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CountGoodNodesInBinaryTreeTest {
    private val sut = CountGoodNodesInBinaryTree.Solution()

    private class TestData(val root: TreeNode?, val result: Int)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(TreeNodeUtil.generateTreeNodeOrNull(listOf(3, 1, 4, 3, null, 1, 5)), 4),
                TestData(TreeNodeUtil.generateTreeNodeOrNull(listOf(3, 3, null, 4, 2)), 3),
                TestData(TreeNodeUtil.generateTreeNodeOrNull(listOf(1)), 1),
            )

        for (testData in testDataList) {
            assertEquals(
                testData.result,
                sut.goodNodes(testData.root),
            )
        }
    }
}
