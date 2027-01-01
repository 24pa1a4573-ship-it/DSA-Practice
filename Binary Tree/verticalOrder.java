// Given the root of a binary tree, calculate the vertical order traversal of the binary tree.

// For each node at position (row, col), its left and right children will be at positions (row + 1, col - 1) and (row + 1, col + 1) respectively. The root of the tree is at (0, 0).

// The vertical order traversal of a binary tree is a list of top-to-bottom orderings for each column index starting from the leftmost column and ending on the rightmost column. There may be multiple nodes in the same row and same column. In such a case, sort these nodes by their values.

// Return the vertical order traversal of the binary tree.

 

// Example 1:


// Input: root = [3,9,20,null,null,15,7]
// Output: [[9],[3,15],[20],[7]]
// Explanation:
// Column -1: Only node 9 is in this column.
// Column 0: Nodes 3 and 15 are in this column in that order from top to bottom.
// Column 1: Only node 20 is in this column.
// Column 2: Only node 7 is in this column.
// Example 2:


// Input: root = [1,2,3,4,5,6,7]
// Output: [[4],[2],[1,5,6],[3],[7]]
// Explanation:
// Column -2: Only node 4 is in this column.
// Column -1: Only node 2 is in this column.
// Column 0: Nodes 1, 5, and 6 are in this column.
//           1 is at the top, so it comes first.
//           5 and 6 are at the same position (2, 0), so we order them by their value, 5 before 6.
// Column 1: Only node 3 is in this column.
// Column 2: Only node 7 is in this column.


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
class Tuple{
    TreeNode root;
    int col, row;
    Tuple(TreeNode root, int col, int row){
        this.root=root;
        this.col=col;
        this.row=row;
    }
}
class Solution {
    // public int treeHeight(TreeNode root){
    //     if(root==null) return 0;
    //     int leftSide=(root.left!=null)?  1+treeHeight(root.left): 0;
    //     int rightSide=(root.right!=null)? treeHeight(root.right)-1: 0;

    //     return Math.max(leftSide,rightSide);
    // }
    public List<List<Integer>> verticalTraversal(TreeNode root1) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root1==null) return ans;
        Queue<Tuple> q = new LinkedList<>();
        TreeMap<Integer, TreeMap<Integer,PriorityQueue<Integer>>> tm = new TreeMap<>();   // col,  treemap<row, rowValues>
        q.offer(new Tuple(root1,0,0));
        while(!q.isEmpty()){
            Tuple curr=q.poll();
            TreeNode root=curr.root;
            int col=curr.col;
            int row=curr.row;
            if(!tm.containsKey(col)) tm.put(col, new TreeMap<>());
            if(!tm.get(col).containsKey(row)) tm.get(col).put(row, new PriorityQueue<>());
            tm.get(col).get(row).offer(root.val);
            if(root.left!=null) q.offer(new Tuple(root.left,col-1,row+1));
            if(root.right!=null) q.offer(new Tuple(root.right, col+1,row+1));

        }
        for(TreeMap<Integer, PriorityQueue<Integer>> col: tm.values()){
            ArrayList<Integer> arr = new ArrayList<>();
            for(PriorityQueue<Integer> val: col.values()){
                while(!val.isEmpty()){
                    arr.add(val.poll());
                }
            }
            ans.add(arr);
        }
        return ans;
        
    }
}
