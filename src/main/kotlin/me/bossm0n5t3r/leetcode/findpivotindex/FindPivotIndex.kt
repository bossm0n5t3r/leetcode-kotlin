package me.bossm0n5t3r.leetcode.findpivotindex

class FindPivotIndex {
    class Solution {
        fun pivotIndex(nums: IntArray): Int {
            val total = nums.sum()
            var leftSum = 0
            for (i in nums.indices) {
                if (leftSum == total - leftSum - nums[i]) return i
                leftSum += nums[i]
            }
            return -1
        }
    }
}
