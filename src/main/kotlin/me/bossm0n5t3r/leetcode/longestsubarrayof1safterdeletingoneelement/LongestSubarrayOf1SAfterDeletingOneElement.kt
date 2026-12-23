package me.bossm0n5t3r.leetcode.longestsubarrayof1safterdeletingoneelement

class LongestSubarrayOf1SAfterDeletingOneElement {
    class Solution {
        fun longestSubarray(nums: IntArray): Int {
            var (s, e) = 0 to 0
            var tmpK = 1
            var answer = 0
            while (e < nums.size) {
                if (nums[e] == 0) tmpK--
                while (tmpK < 0) {
                    if (nums[s] == 0) tmpK++
                    s++
                }
                answer = maxOf(answer, e - s)
                e++
            }
            return answer
        }
    }
}
