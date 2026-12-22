package me.bossm0n5t3r.leetcode.kidswiththegreatestnumberofcandies

class KidsWithTheGreatestNumberOfCandies {
    class Solution {
        fun kidsWithCandies(candies: IntArray, extraCandies: Int): List<Boolean> {
            val maxCandies = candies.max()
            return candies.map { it + extraCandies >= maxCandies }
        }
    }
}
