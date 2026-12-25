// 938. Remove duplicates from sorted DLL
// Given the head of a doubly linked list with its values sorted in non-decreasing order. Remove all duplicate occurrences of any value in the list so that only distinct values are present in the list.

// Return the head of the modified linked list.

// Example 1:
// Input: head -> 1 <-> 1 <-> 3 <-> 3 <-> 4 <-> 5

// Output: head -> 1 <-> 3 <-> 4 <-> 5

// Explanation: head -> 1 <-> 1 <-> 3 <-> 3 <-> 4 <-> 5

// The underlined nodes were deleted to get the desired result.

// Example 2:
// Input: head -> 1 <-> 1 <-> 1 <-> 1 <-> 1 <-> 2

// Output: head -> 1 <-> 2

// Explanation: head -> 1 <-> 1 <-> 1 <-> 1 <-> 1 <-> 2

// The underlined nodes were deleted to get the desired result.


/*Definition of doubly linked list:
class ListNode {
    int val;
    ListNode next;
    ListNode prev;

    ListNode() {
        val = 0;
        next = null;
        prev = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
        prev = null;
    }

    ListNode(int data1, ListNode next1, ListNode prev1) {
        val = data1;
        next = next1;
        prev = prev1;
    }
}
 */

class Solution {
    public ListNode removeDuplicates(ListNode head) {
        while(head==null || head.next==null) return head;
        ListNode curr=head;
        while(curr!=null && curr.next!=null){
            if(curr.val==curr.next.val){
                if(curr==head) head=head.next;
                ListNode prevNode=curr.prev;
                ListNode nextNode=curr.next;
                if(prevNode!=null) prevNode.next=nextNode;
                if(nextNode!=null) nextNode.prev=prevNode;
                curr=nextNode;
            }
            else curr=curr.next;
        }
        return head;

    }
}
