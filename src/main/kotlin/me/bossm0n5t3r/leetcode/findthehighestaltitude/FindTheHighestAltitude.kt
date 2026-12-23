package me.bossm0n5t3r.leetcode.findthehighestaltitude

class FindTheHighestAltitude {
    class Solution {
        fun largestAltitude(gain: IntArray): Int {
            var answer = 0
            var altitude = 0
            for (diff in gain) {
                altitude += diff
                if (altitude > answer) answer = altitude
            }
            return answer
        }
    }
}
