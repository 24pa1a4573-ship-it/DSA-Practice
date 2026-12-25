// 1011. Delete all occurrences of a key in DLL
// Given the head of a doubly linked list and an integer target. Delete all nodes in the linked list with the value target and return the head of the modified linked list.

// Example 1:
// Input: head -> 1 <-> 2 <-> 3 <-> 1 <-> 4, target = 1

// Output: head -> 2 <-> 3 <-> 4

// Explanation: All nodes with the value 1 were removed.

// Example 2:
// Input: head -> 2 <-> 3 <-> -1 <-> 4 <-> 2, target = 2

// Output: head -> 3 <-> -1 <-> 4

// Explanation: All nodes with the value 2 were removed.

// Note that the value of head is changed.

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
    public ListNode deleteAllOccurrences(ListNode head, int target) {
        while(head!=null && head.val==target){
            head=head.next;
            if(head!=null) head.prev=null;
        } 
        ListNode curr=head;
        while(curr!=null){
            if(curr.val==target){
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
