package me.bossm0n5t3r.leetcode.containerwithmostwater

class ContainerWithMostWater {
    class Solution {
        fun maxArea(height: IntArray): Int {
            var (left, right) = 0 to height.lastIndex
            var area = 0
            while (left < right) {
                area = maxOf(area, (right - left) * minOf(height[left], height[right]))
                if (height[left] < height[right]) left++ else right--
            }
            return area
        }
    }
}
