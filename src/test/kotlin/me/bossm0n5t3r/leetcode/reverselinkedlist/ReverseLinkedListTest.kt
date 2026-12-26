package me.bossm0n5t3r.leetcode.reverselinkedlist

import me.bossm0n5t3r.leetcode.utils.ListNode
import me.bossm0n5t3r.leetcode.utils.ListNodeUtil
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ReverseLinkedListTest {
    private val sut = ReverseLinkedList.Solution()

    private class TestData(val head: ListNode?, val result: ListNode?)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(
                    ListNodeUtil.generateListNode(1, 2, 3, 4, 5),
                    ListNodeUtil.generateListNode(5, 4, 3, 2, 1),
                ),
                TestData(ListNodeUtil.generateListNode(1, 2), ListNodeUtil.generateListNode(2, 1)),
                TestData(ListNodeUtil.generateListNode(), ListNodeUtil.generateListNode()),
            )

        for (testData in testDataList) {
            assertTrue {
                ListNodeUtil.isEqual(sut.reverseList(testData.head), testData.result)
            }
        }
    }
}
