package me.bossm0n5t3r.leetcode.reversevowelsofastring

class ReverseVowelsOfAString {
    class Solution {
        fun reverseVowels(s: String): String {
            val charArray = s.toCharArray()
            var reverseIndex = s.lastIndex
            val vowels = setOf('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U')
            for (i in s.indices) {
                if (i >= reverseIndex) break
                if (charArray[i] in vowels) {
                    while (charArray[reverseIndex] !in vowels) {
                        reverseIndex--
                    }
                    val tmp = charArray[i]
                    charArray[i] = charArray[reverseIndex]
                    charArray[reverseIndex] = tmp
                    reverseIndex--
                }
            }
            return String(charArray)
        }
    }
}
