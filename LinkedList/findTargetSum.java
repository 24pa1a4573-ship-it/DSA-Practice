// 916. Find Pairs with Given Sum in Doubly Linked List
// Given the head of a sorted doubly linked list of positive distinct integers, and a target integer, return a 2D array containing all unique pairs of nodes (a, b) such that a + b == target.

// Each pair should be returned as a 2-element array [a, b] with a < b. The list is sorted in ascending order. If there are no such pairs, return an empty list.

// Example 1:
// Input: head = [1, 2, 4, 5, 6, 8, 9], target = 7

// Output: [[1, 6], [2, 5]]

// Explanation:

// 1 + 6 = 7 and 2 + 5 = 7 are the valid pairs.

// Example 2:
// Input: head = [1, 5, 6], target = 6

// Output: [[1, 5]]

// Explanation:

// 1 + 5 = 6 is the only valid pair.

/*
class ListNode {
    int val;
    ListNode next;
    ListNode prev;
    
    ListNode(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}
*/
// It is not Optimised code. for optimised use 2 pointers approach left is at head and right is at last position. Compare and move pointers.
class Solution {
    public List<List<Integer>> findPairsWithGivenSum(ListNode head, int target) {
        // Your code goes here
        List<List<Integer>> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        if(head==null || head.next==null) return ans;
        ListNode curr=head;
        while(curr!=null){
            if(set.contains(curr.val)){
                int value=-1*(curr.val-target);
                if(value!=curr.val){
                    List<Integer> temp = new ArrayList<>();
                    temp.add(value);
                    temp.add(curr.val);
                    ans.add(temp);

                }
            }
            set.add(target-curr.val);
            curr=curr.next;
        }
        Collections.reverse(ans);
        return ans;
    }
}
