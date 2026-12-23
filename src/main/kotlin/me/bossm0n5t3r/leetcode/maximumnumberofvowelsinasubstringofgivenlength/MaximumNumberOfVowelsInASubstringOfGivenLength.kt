package me.bossm0n5t3r.leetcode.maximumnumberofvowelsinasubstringofgivenlength

class MaximumNumberOfVowelsInASubstringOfGivenLength {
    class Solution {
        fun maxVowels(s: String, k: Int): Int {
            val vowelsSet = setOf('a', 'e', 'i', 'o', 'u')
            var vowels = 0
            for (i in 0 until k) if (s[i] in vowelsSet) vowels++

            var maxVowels = vowels
            for (i in k until s.length) {
                if (s[i - k] in vowelsSet) vowels--
                if (s[i] in vowelsSet) vowels++
                maxVowels = maxOf(maxVowels, vowels)
            }

            return maxVowels
        }
    }
}
