package me.bossm0n5t3r.leetcode.oddevenlinkedlist

import me.bossm0n5t3r.leetcode.utils.ListNode
import me.bossm0n5t3r.leetcode.utils.ListNodeUtil
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class OddEvenLinkedListTest {
    private val sut = OddEvenLinkedList.Solution()

    private class TestData(val head: ListNode?, val result: ListNode?)

    @Test
    fun test() {
        val testDataList =
            listOf(
                TestData(
                    ListNodeUtil.generateListNode(1, 2, 3, 4, 5),
                    ListNodeUtil.generateListNode(1, 3, 5, 2, 4),
                ),
                TestData(
                    ListNodeUtil.generateListNode(2, 1, 3, 5, 6, 4, 7),
                    ListNodeUtil.generateListNode(2, 3, 6, 7, 1, 5, 4),
                ),
                TestData(
                    ListNodeUtil.generateListNode(1, 2, 3, 4, 5, 6, 7, 8),
                    ListNodeUtil.generateListNode(1, 3, 5, 7, 2, 4, 6, 8),
                ),
                TestData(ListNodeUtil.generateListNode(1, 1), ListNodeUtil.generateListNode(1, 1)),
            )

        for (testData in testDataList) {
            assertTrue {
                ListNodeUtil.isEqual(sut.oddEvenList(testData.head), testData.result)
            }
        }
    }
}
