package me.bossm0n5t3r.leetcode.reversewordsinastring

class ReverseWordsInAString {
    class Solution {
        fun reverseWords(s: String): String {
            return s.trim().split(" ").filter { it.isNotBlank() }.reversed().joinToString(" ")
        }
    }
}
