package me.bossm0n5t3r.leetcode.equalrowandcolumnpairs

class EqualRowAndColumnPairs {
    class Solution {
        fun equalPairs(grid: Array<IntArray>): Int {
            val n = grid.size
            var pairs = 0
            for (r in 0 until n) {
                for (c in 0 until n) {
                    var isEqual = true
                    for (i in 0 until n) {
                        if (grid[r][i] != grid[i][c]) {
                            isEqual = false
                            break
                        }
                    }
                    if (isEqual) pairs++
                }
            }
            return pairs
        }
    }
}
