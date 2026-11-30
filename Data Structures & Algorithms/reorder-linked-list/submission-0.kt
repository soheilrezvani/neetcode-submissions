/**
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */

class Solution {
    fun reorderList(head: ListNode?): Unit {
        if (head?.next == null) return

        var slow = head
        var fast = head

        //1.fine the middle of the list (slow stops at end of first half)
        while (fast?.next != null && fast.next?.next != null){
            slow = slow?.next
            fast = fast.next?.next
        }


        //2. reverse the second half
        var prev: ListNode? = null
        var curr = slow?.next
        slow?.next = null // disconnect the first half 

        while (curr != null){
            val tempNext = curr.next
            curr.next = prev
            prev = curr
            curr = tempNext
        }

        //3. merge two halves(first half: head, second half: prev)
        var first = head
        var second = prev
        while (second != null){
            var temp1 = first?.next
            var temp2 = second.next

            first?.next = second
            second.next = temp1

            first = temp1
            second = temp2
        }
    }
}
