// Given the root of a binary tree, imagine yourself standing on the right side of it, return the values of the nodes you can see ordered from top to bottom.

 

// Example 1:

// Input: root = [1,2,3,null,5,null,4]

// Output: [1,3,4]


// Example 2:
// Input: root = [1,2,3,4,null,null,null,5]

// Output: [1,3,4,5]



// Example 3:

// Input: root = [1,null,3]

// Output: [1,3]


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
 
class Solution {
    public void rightview(TreeNode root, int ht, List<Integer> ls){
        if(root==null) return;
        if(ls.size()==ht) ls.add(root.val);
        rightview(root.right, ht+1, ls);
        rightview(root.left, ht+1, ls);
    }
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root==null) return ans;
        rightview(root,0,ans);
        return ans;
        

    }
}
