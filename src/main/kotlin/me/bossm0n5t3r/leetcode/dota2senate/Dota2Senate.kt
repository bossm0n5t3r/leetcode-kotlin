package me.bossm0n5t3r.leetcode.dota2senate

class Dota2Senate {
    class Solution {
        fun predictPartyVictory(senate: String): String {
            var bannedRadiant = 0
            var bannedDire = 0
            var totalRadiants = 0
            var totalDires = 0
            for (senator in senate) {
                when (senator) {
                    'R' -> totalRadiants++
                    'D' -> totalDires++
                }
            }
            val queue =
                ArrayDeque<Char>().apply {
                    this.addAll(senate.toList())
                }
            while (totalRadiants != 0 && totalDires != 0) {
                val cur = queue.removeFirstOrNull() ?: break
                if (cur == 'R') {
                    if (bannedRadiant > 0) {
                        bannedRadiant--
                        totalRadiants--
                    } else {
                        queue.add(cur)
                        bannedDire++
                    }
                } else {
                    if (bannedDire > 0) {
                        bannedDire--
                        totalDires--
                    } else {
                        queue.add(cur)
                        bannedRadiant++
                    }
                }
            }
            return if (queue.removeFirstOrNull() == 'R') "Radiant" else "Dire"
        }
    }
}
