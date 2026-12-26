package me.bossm0n5t3r.leetcode.deletethemiddlenodeofalinkedlist

import me.bossm0n5t3r.leetcode.utils.ListNode
import me.bossm0n5t3r.leetcode.utils.ListNodeUtil
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class DeleteTheMiddleNodeOfALinkedListTest {
    private val sut = DeleteTheMiddleNodeOfALinkedList.Solution()

    private class TestData(val head: ListNode?, val result: ListNode?)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(
                    ListNodeUtil.generateListNode(1, 3, 4, 7, 1, 2, 6),
                    ListNodeUtil.generateListNode(1, 3, 4, 1, 2, 6),
                ),
                TestData(
                    ListNodeUtil.generateListNode(1, 2, 3, 4),
                    ListNodeUtil.generateListNode(1, 2, 4),
                ),
                TestData(ListNodeUtil.generateListNode(2, 1), ListNodeUtil.generateListNode(2)),
                TestData(ListNodeUtil.generateListNode(1), ListNodeUtil.generateListNode()),
            )

        for (testData in testDataList) {
            val result = sut.deleteMiddle(testData.head)
            assertTrue { ListNodeUtil.isEqual(result, testData.result) }
        }
    }
}
