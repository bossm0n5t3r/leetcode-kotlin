package me.bossm0n5t3r.leetcode.maxconsecutiveonesiii

class MaxConsecutiveOnesIII {
    class Solution {
        fun longestOnes(nums: IntArray, k: Int): Int {
            var (s, e) = 0 to 0
            var tmpK = k
            var answer = 0
            while (e < nums.size) {
                if (nums[e] == 0) tmpK--
                while (tmpK < 0) {
                    if (nums[s] == 0) tmpK++
                    s++
                }
                answer = maxOf(answer, e - s + 1)
                e++
            }
            return answer
        }
    }
}
