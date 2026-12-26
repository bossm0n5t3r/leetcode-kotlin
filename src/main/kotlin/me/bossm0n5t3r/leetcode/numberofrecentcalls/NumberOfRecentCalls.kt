package me.bossm0n5t3r.leetcode.numberofrecentcalls

class NumberOfRecentCalls {
    class RecentCounter {
        private val requestRange = 3000
        private val requests = mutableListOf<Int>()

        fun ping(t: Int): Int {
            requests.add(t)
            return requests.count { it >= t - requestRange }
        }
    }
}
