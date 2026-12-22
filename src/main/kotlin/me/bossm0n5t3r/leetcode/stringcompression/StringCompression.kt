package me.bossm0n5t3r.leetcode.stringcompression

class StringCompression {
    class Solution {
        fun compress(chars: CharArray): Int {
            val result = StringBuilder()
            var prev = chars.first()
            var count = 1
            for (i in 1 until chars.size) {
                val cur = chars[i]
                if (cur == prev) {
                    count++
                    continue
                }
                result.append(prev)
                if (count > 1) {
                    result.append(count)
                    count = 1
                }
                prev = cur
            }
            result.append(prev)
            if (count > 1) {
                result.append(count)
            }
            for (i in result.indices) {
                chars[i] = result[i]
            }
            return result.length
        }
    }
}
