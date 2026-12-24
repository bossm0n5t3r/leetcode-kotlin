package me.bossm0n5t3r.leetcode.asteroidcollision

class AsteroidCollision {
    class Solution {
        fun asteroidCollision(asteroids: IntArray): IntArray {
            val stack = ArrayDeque<Int>()
            for (asteroid in asteroids) {
                if (stack.isEmpty()) {
                    stack.addLast(asteroid)
                    continue
                }
                collision(stack, asteroid)
            }
            return stack.toIntArray()
        }

        private fun collision(stack: ArrayDeque<Int>, asteroid: Int) {
            val peek = stack.lastOrNull()
            if (peek == null || peek < 0 || asteroid > 0) {
                stack.addLast(asteroid)
                return
            }
            if (peek + asteroid <= 0) {
                stack.removeLastOrNull()
                if (peek + asteroid < 0) {
                    collision(stack, asteroid)
                }
            }
        }
    }
}
