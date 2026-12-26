package me.bossm0n5t3r.leetcode.countgoodnodesinbinarytree

import me.bossm0n5t3r.leetcode.utils.TreeNode

class CountGoodNodesInBinaryTree {
    class Solution {
        fun goodNodes(root: TreeNode?): Int {
            if (root == null) return 0
            var countGoodNode = 0
            val stack = ArrayDeque<Pair<Int, TreeNode>>()
            stack.add(root.`val` to root)
            while (stack.isNotEmpty()) {
                val (curMax, curTreeNode) = stack.removeLastOrNull() ?: break
                val nextMax =
                    if (curTreeNode.`val` >= curMax) {
                        countGoodNode++
                        curTreeNode.`val`
                    } else {
                        curMax
                    }
                curTreeNode.left?.let { stack.add(nextMax to it) }
                curTreeNode.right?.let { stack.add(nextMax to it) }
            }
            return countGoodNode
        }
    }
}
