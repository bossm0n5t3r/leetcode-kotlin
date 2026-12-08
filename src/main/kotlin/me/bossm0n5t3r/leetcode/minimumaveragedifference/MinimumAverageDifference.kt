package me.bossm0n5t3r.leetcode.minimumaveragedifference

class MinimumAverageDifference {
    class Solution {
        class Acc(
            var leftSum: Long = 0,
            var leftCount: Int = 0,
            var rightSum: Long = 0,
            var rightCount: Int = 0,
        ) {
            constructor(nums: List<Long>) : this(0, 0, nums.sum(), nums.size)

            fun update(num: Long) {
                leftSum += num
                leftCount++
                rightSum -= num
                rightCount--
            }

            private fun getAverage(sum: Long, count: Int) = if (count == 0) 0 else sum / count

            private fun abs(a: Long): Long = if (a > 0) a else -a

            fun getAverageDifference(): Long {
                val left = getAverage(leftSum, leftCount)
                val right = getAverage(rightSum, rightCount)
                return abs(left - right)
            }
        }

        fun minimumAverageDifference(nums: IntArray): Int {
            val list = nums.map { it.toLong() }
            val acc = Acc(list)
            var result = Int.MAX_VALUE
            var tmp = Long.MAX_VALUE
            for ((index, num) in list.withIndex()) {
                acc.update(num)
                val avg = acc.getAverageDifference()
                if (avg < tmp) {
                    tmp = avg
                    result = index
                }
            }
            return result
        }
    }
}
