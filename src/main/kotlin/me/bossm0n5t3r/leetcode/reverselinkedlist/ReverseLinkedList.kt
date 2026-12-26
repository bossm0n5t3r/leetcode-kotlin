package me.bossm0n5t3r.leetcode.reverselinkedlist

import me.bossm0n5t3r.leetcode.utils.ListNode

class ReverseLinkedList {
    class Solution {
        fun reverseList(head: ListNode?): ListNode? {
            if (head?.next == null) {
                return head
            }

            val newHead = reverseList(head.next)

            head.next?.next = head
            head.next = null

            return newHead
        }
    }
}
