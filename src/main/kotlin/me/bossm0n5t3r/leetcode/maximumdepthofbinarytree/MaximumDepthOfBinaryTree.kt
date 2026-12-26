package me.bossm0n5t3r.leetcode.maximumdepthofbinarytree

import me.bossm0n5t3r.leetcode.utils.TreeNode

class MaximumDepthOfBinaryTree {
    class Solution {
        fun maxDepth(root: TreeNode?): Int {
            if (root == null) return 0
            var depth = 0
            val trees = ArrayDeque<TreeNode>()
            trees.add(root)
            while (trees.isNotEmpty()) {
                var count = trees.size
                while (count-- > 0) {
                    val cur = trees.removeFirstOrNull() ?: break
                    cur.left?.let { trees.add(it) }
                    cur.right?.let { trees.add(it) }
                }
                depth++
            }
            return depth
        }
    }
}
