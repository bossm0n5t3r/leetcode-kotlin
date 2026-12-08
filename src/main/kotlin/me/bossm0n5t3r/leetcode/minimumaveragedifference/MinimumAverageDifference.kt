package me.bossm0n5t3r.leetcode.minimumaveragedifference

class MinimumAverageDifference {
    class Solution {
        fun minimumAverageDifference(nums: IntArray): Int {
            val totalSum = nums.sumOf { it.toLong() }
            var leftSum = 0L
            var minDifference = Long.MAX_VALUE
            var result = 0

            for (index in nums.indices) {
                leftSum += nums[index]

                val leftAverage = leftSum / (index + 1)
                val rightCount = nums.size - index - 1
                val rightAverage = if (rightCount == 0) 0 else (totalSum - leftSum) / rightCount
                val averageDifference = kotlin.math.abs(leftAverage - rightAverage)

                if (averageDifference < minDifference) {
                    minDifference = averageDifference
                    result = index
                }
            }

            return result
        }
    }
}
