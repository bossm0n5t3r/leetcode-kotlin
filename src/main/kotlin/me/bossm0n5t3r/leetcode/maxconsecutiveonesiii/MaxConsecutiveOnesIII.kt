package me.bossm0n5t3r.leetcode.maxconsecutiveonesiii

class MaxConsecutiveOnesIII {
    class Solution {
        fun longestOnes(nums: IntArray, k: Int): Int {
            var (s, e) = 0 to 0
            var tmpK = k
            while (e < nums.size) {
                if (nums[e] == 0) {
                    tmpK--
                }
                if (tmpK < 0) {
                    if (nums[s] == 0) {
                        tmpK++
                    }
                    s++
                }
                e++
            }
            return e - s
        }
    }
}
