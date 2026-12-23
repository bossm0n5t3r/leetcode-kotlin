package me.bossm0n5t3r.leetcode.maximumaveragesubarrayi

class MaximumAverageSubarrayI {
    class Solution {
        fun findMaxAverage(nums: IntArray, k: Int): Double {
            var subarraySum = 0.0
            for (i in 0 until k) subarraySum += nums[i]

            var maxAverage = subarraySum / k
            for (i in k until nums.size) {
                subarraySum -= nums[i - k]
                subarraySum += nums[i]
                maxAverage = maxOf(maxAverage, subarraySum / k)
            }

            return maxAverage
        }
    }
}
