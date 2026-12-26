package me.bossm0n5t3r.leetcode.pathsumiii

import me.bossm0n5t3r.leetcode.utils.TreeNode

class PathSumIII {
    class Solution {
        fun pathSum(root: TreeNode?, targetSum: Int): Int {
            if (root == null) return 0
            val targetSumAsLong = targetSum.toLong()
            var result = 0
            val stack = ArrayDeque<Pair<TreeNode, List<Int>>>()
            stack.add(root to emptyList())
            while (stack.isNotEmpty()) {
                val (curTree, previous) = stack.removeLastOrNull() ?: break
                val next = previous + curTree.`val`
                var tmp = 0L
                for (i in next.lastIndex downTo 0) {
                    tmp += next[i]
                    if (tmp == targetSumAsLong) {
                        result++
                    }
                }
                curTree.left?.let { stack.add(it to next) }
                curTree.right?.let { stack.add(it to next) }
            }
            return result
        }
    }
}
