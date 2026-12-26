package me.bossm0n5t3r.leetcode.decodestring

class DecodeString {
    class Solution {
        fun decodeString(s: String): String {
            val numbers = setOf('0', '1', '2', '3', '4', '5', '6', '7', '8', '9')
            val repeatStack = ArrayDeque<Pair<Int, Int>>()
            var numOfRepeats = 0
            return buildString {
                for (c in s) {
                    when (c) {
                        in numbers -> numOfRepeats = numOfRepeats * 10 + (c - '0')
                        '[' -> {
                            repeatStack += (numOfRepeats to length)
                            numOfRepeats = 0
                        }
                        ']' -> {
                            val (repeats, startIdx) = repeatStack.removeLast()
                            if (repeats > 1) {
                                val substring = this.substring(startIdx)
                                repeat(repeats - 1) { append(substring) }
                            }
                        }
                        else -> append(c)
                    }
                }
            }
        }
    }
}
