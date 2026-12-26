package me.bossm0n5t3r.leetcode.maximumtwinsumofalinkedlist

import me.bossm0n5t3r.leetcode.utils.ListNode

class MaximumTwinSumOfALinkedList {
    class Solution {
        fun pairSum(head: ListNode?): Int {
            var cur = head
            var reverse = reverseList(cur)
            var twinSum = 0
            while (cur != null && reverse != null) {
                val tmp = cur.`val` + reverse.`val`
                if (tmp > twinSum) twinSum = tmp
                cur = cur.next
                reverse = reverse.next
            }
            return twinSum
        }

        private fun reverseList(head: ListNode?): ListNode? {
            if (head?.next == null) return head
            var cur = head
            var last: ListNode? = null
            var tmp: ListNode
            while (cur != null) {
                tmp = ListNode(cur.`val`)
                tmp.next = last
                last = tmp
                cur = cur.next
            }
            return last
        }
    }
}
