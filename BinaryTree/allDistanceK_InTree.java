// 863. All Nodes Distance K in Binary Tree
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given the root of a binary tree, the value of a target node target, and an integer k, return an array of the values of all nodes that have a distance k from the target node.

// You can return the answer in any order.

 

// Example 1:


// Input: root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
// Output: [7,4,1]
// Explanation: The nodes that are a distance 2 from the target node (with value 5) have values 7, 4, and 1.
// Example 2:

// Input: root = [1], target = 1, k = 3
// Output: []


/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public void markparents(TreeNode root, HashMap<TreeNode, TreeNode> map){
        if(root==null) return;
        if(root.left!=null){
            map.put(root.left, root);
            markparents(root.left, map);
        }
        if(root.right!=null){
            map.put(root.right, root);
            markparents(root.right, map);
        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans = new ArrayList<>();
        HashMap<TreeNode, TreeNode> parMap = new HashMap<>();
        markparents(root,parMap);
        HashSet<Integer> visited = new HashSet<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(target);
        visited.add(target.val);
        int dis=0;
        while(!q.isEmpty()){
            if(dis==k) break;
            dis++;
            int size=q.size();
            for(int i=0;i<size;i++){
                TreeNode temp=q.poll();
                if(parMap.containsKey(temp) && !visited.contains(parMap.get(temp).val)){
                    visited.add(parMap.get(temp).val);
                    q.offer(parMap.get(temp));
                }
                if(temp.left!=null && !visited.contains(temp.left.val)){
                    visited.add(temp.left.val);
                    q.offer(temp.left);
                }
                if(temp.right!=null && !visited.contains(temp.right.val)){
                    visited.add(temp.right.val);
                    q.offer(temp.right);
                }

            }
        }
        while(!q.isEmpty()) ans.add(q.poll().val);
        return ans;
    }
}
