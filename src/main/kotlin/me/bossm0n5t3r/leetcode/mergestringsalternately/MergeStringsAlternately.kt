package me.bossm0n5t3r.leetcode.mergestringsalternately

class MergeStringsAlternately {
    class Solution {
        fun mergeAlternately(word1: String, word2: String): String {
            return word1.zip(word2).joinToString("") { "${it.first}${it.second}" } +
                if (word1.length > word2.length) word1.drop(word2.length)
                else word2.drop(word1.length)
        }
    }
}
