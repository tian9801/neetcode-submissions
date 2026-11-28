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


    public List<Integer> rightSideView(TreeNode root) {
        ArrayList<Integer> results = new ArrayList<>();
        if (root == null) {
            return results;
        }
        
        bfs(root, results);

        return results;
    }

    public void bfs (TreeNode root, List<Integer> results) {
        // if this root is null, then we have reached the end
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        while(!queue.isEmpty()) {
            int size = queue.size();
            
            for (int i = 0; i < size; i++) {
                TreeNode curr = queue.poll();
                if (i == size - 1) {
                    results.add(curr.val);
                }

                if (curr.left != null) {
                    queue.offer(curr.left);
                } 
                if (curr.right != null) {
                    queue.offer(curr.right);
                }
            }
        }

    }
}
