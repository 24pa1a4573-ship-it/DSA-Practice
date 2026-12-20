// Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. 
//   (i.e., from left to right, then right to left for the next level and alternate between).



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
    public void reverseList(List<Integer> li){
        int i=0, j=li.size()-1;
        while(i<j){
            int temp=li.get(i);
            li.set(i,li.get(j));
            li.set(j,temp);
            i++;
            j--;
        }
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans;
        boolean is_reverse = false;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(q.size()>0){
            List<Integer> temp = new ArrayList<>();
            int qSize = q.size();
            while(qSize-->0){
                TreeNode curr = q.poll();
                temp.add(curr.val);
                if(curr.left!=null) q.offer(curr.left);
                if(curr.right!=null) q.offer(curr.right);
            }
            if(is_reverse){
                reverseList(temp);
            }
            is_reverse=!is_reverse;
            ans.add(temp);
        }
        return ans;

    }
}
