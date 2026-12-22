package me.bossm0n5t3r.leetcode.canplaceflowers

class CanPlaceFlowers {
    class Solution {
        fun canPlaceFlowers(flowerbed: IntArray, n: Int): Boolean {
            var flowers = n
            val extendedFlowerBed = intArrayOf(0) + flowerbed + 0
            for (index in 1..flowerbed.size) {
                if (flowers == 0) break
                if (
                    extendedFlowerBed[index] == 0 &&
                        extendedFlowerBed[index - 1] == 0 &&
                        extendedFlowerBed[index + 1] == 0
                ) {
                    flowers--
                    extendedFlowerBed[index] = 1
                }
            }
            return flowers == 0
        }
    }
}
