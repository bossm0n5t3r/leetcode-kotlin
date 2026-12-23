package me.bossm0n5t3r.leetcode.issubsequence

class IsSubsequence {
    class Solution {
        fun isSubsequence(s: String, t: String): Boolean {
            if (s.length > t.length) return false
            var sIndex = 0
            var tIndex = 0
            while (sIndex < s.length) {
                if (tIndex == t.length) return false
                if (s[sIndex] == t[tIndex]) {
                    sIndex++
                }
                tIndex++
            }
            return sIndex == s.length
        }
    }
}
