package me.bossm0n5t3r.leetcode.movezeroes

class MoveZeroes {
    class Solution {
        fun moveZeroes(nums: IntArray) {
            var index = 0
            for (i in nums.indices) {
                if (nums[i] != 0) {
                    nums[index++] = nums[i]
                }
            }
            for (i in index until nums.size) nums[i] = 0
        }
    }
}
