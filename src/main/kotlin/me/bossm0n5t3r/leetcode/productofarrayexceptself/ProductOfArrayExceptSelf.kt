package me.bossm0n5t3r.leetcode.productofarrayexceptself

class ProductOfArrayExceptSelf {
    class Solution {
        fun productExceptSelf(nums: IntArray): IntArray {
            val result = IntArray(nums.size)
            var prefix = 1
            for (i in nums.indices) {
                result[i] = prefix
                prefix *= nums[i]
            }

            var suffix = 1
            for (i in nums.lastIndex downTo 0) {
                result[i] *= suffix
                suffix *= nums[i]
            }
            return result
        }
    }
}
