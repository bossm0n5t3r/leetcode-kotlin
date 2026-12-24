package me.bossm0n5t3r.leetcode.uniquenumberofoccurrences

class UniqueNumberOfOccurrences {
    class Solution {
        fun uniqueOccurrences(arr: IntArray): Boolean {
            val frequency = mutableMapOf<Int, Int>()
            for (number in arr) {
                frequency[number] = frequency.getOrDefault(number, 0) + 1
            }
            return frequency.values.let { it.size == it.toSet().size }
        }
    }
}
