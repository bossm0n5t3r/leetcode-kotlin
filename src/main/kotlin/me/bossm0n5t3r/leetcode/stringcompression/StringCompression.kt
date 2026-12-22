package me.bossm0n5t3r.leetcode.stringcompression

class StringCompression {
    class Solution {
        fun compress(chars: CharArray): Int {
            var read = 0
            var write = 0
            while (read < chars.size) {
                val start = read
                val char = chars[read++]
                while (read < chars.size && chars[read] == char) {
                    read++
                }

                chars[write++] = char
                val count = read - start
                if (count > 1) {
                    var place = 1
                    while (count / place >= 10) {
                        place *= 10
                    }
                    while (place > 0) {
                        chars[write++] = (count / place % 10).digitToChar()
                        place /= 10
                    }
                }
            }
            return write
        }
    }
}
