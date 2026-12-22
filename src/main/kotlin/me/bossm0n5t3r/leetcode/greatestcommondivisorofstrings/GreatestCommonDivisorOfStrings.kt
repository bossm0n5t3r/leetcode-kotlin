package me.bossm0n5t3r.leetcode.greatestcommondivisorofstrings

class GreatestCommonDivisorOfStrings {
    class Solution {
        fun gcdOfStrings(str1: String, str2: String): String {
            return if (str1 + str2 != str2 + str1) "" else str1.take(gcd(str1.length, str2.length))
        }

        private fun gcd(x: Int, y: Int): Int {
            return if (x == 0) y else gcd(y % x, x)
        }
    }
}
