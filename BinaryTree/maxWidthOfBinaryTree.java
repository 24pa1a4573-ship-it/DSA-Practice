// 662. Maximum Width of Binary Tree
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given the root of a binary tree, return the maximum width of the given tree.

// The maximum width of a tree is the maximum width among all levels.

// The width of one level is defined as the length between the end-nodes (the leftmost and rightmost non-null nodes), where the null nodes
//between the end-nodes that would be present in a complete binary tree extending down to that level are also counted into the length calculation.

// It is guaranteed that the answer will in the range of a 32-bit signed integer.

 

// Example 1:


// Input: root = [1,3,2,5,3,null,9]
// Output: 4
// Explanation: The maximum width exists in the third level with length 4 (5,3,null,9).
// Example 2:


// Input: root = [1,3,2,5,null,null,9,6,null,7]
// Output: 7
// Explanation: The maximum width exists in the fourth level with length 7 (6,null,null,null,null,null,7).
// Example 3:


// Input: root = [1,3,2,5]
// Output: 2
// Explanation: The maximum width exists in the second level with length 2 (3,2).

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
 class Pair{
    TreeNode root;
    int val;
    Pair(TreeNode root, int val){
        this.root=root;
        this.val=val;
    }
 }
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        int ans=0;
        if(root==null) return ans;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root,0));
        while(!q.isEmpty()){
            int size=q.size();
            Pair p=q.peek();
            int min=p.val;
            int minvalue=0, maxvalue=0;
            for(int i=0;i<size;i++){
                Pair curr=q.poll();
                TreeNode n=curr.root;
                int ind=curr.val;
                if(i==0) minvalue=ind;
                if(i==size-1) maxvalue=ind;
                if(n.left!=null) q.offer(new Pair(n.left, 2*ind+1));
                if(n.right!=null) q.offer(new Pair(n.right, 2*ind+2));
            }
            ans=Math.max(ans, maxvalue-minvalue+1);
        }
        return ans;
    }
}
