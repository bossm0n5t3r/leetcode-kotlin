package me.bossm0n5t3r.leetcode.leafsimilartrees

import me.bossm0n5t3r.leetcode.utils.TreeNode

class LeafSimilarTrees {
    class Solution {
        fun leafSimilar(root1: TreeNode?, root2: TreeNode?): Boolean {
            return getLeaves(root1) == getLeaves(root2)
        }

        private fun getLeaves(root: TreeNode?): List<Int> {
            if (root == null) return emptyList()
            val leaves = mutableListOf<Int>()
            val stack = ArrayDeque<TreeNode>()
            stack.add(root)
            while (stack.isNotEmpty()) {
                val cur = stack.removeLastOrNull() ?: break
                if (cur.left == null && cur.right == null) {
                    leaves += cur.`val`
                    continue
                }
                cur.left?.let { stack.add(it) }
                cur.right?.let { stack.add(it) }
            }
            return leaves
        }
    }
}
