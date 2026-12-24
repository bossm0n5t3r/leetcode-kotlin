package me.bossm0n5t3r.leetcode.removingstarsfromastring

class RemovingStarsFromAString {
    class Solution {
        fun removeStars(s: String): String {
            val stack = ArrayDeque<Char>()
            for (c in s) {
                when (c) {
                    '*' -> if (stack.isNotEmpty()) stack.removeLastOrNull()
                    else -> stack.addLast(c)
                }
            }
            return stack.joinToString("")
        }
    }
}
