package me.bossm0n5t3r.leetcode.increasingtripletsubsequence

class IncreasingTripletSubsequence {
    class Solution {
        fun increasingTriplet(nums: IntArray): Boolean {
            var smallest = Int.MAX_VALUE
            var secondSmallest = Int.MAX_VALUE
            for (num in nums) {
                when {
                    num <= smallest -> smallest = num
                    num <= secondSmallest -> secondSmallest = num
                    else -> return true
                }
            }
            return false
        }
    }
}
