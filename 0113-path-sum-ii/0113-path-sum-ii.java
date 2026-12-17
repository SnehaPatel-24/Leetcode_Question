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

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        dfs(root, targetSum, path, result);

        return result;
    }

    private void dfs(TreeNode root, int remaining,
                     List<Integer> path,
                     List<List<Integer>> result) {

        // Base case: empty node
        if (root == null) {
            return;
        }

        // Include current node
        path.add(root.val);

        // Check if current node is a leaf
        if (root.left == null && root.right == null) {

            if (remaining == root.val) {
                result.add(new ArrayList<>(path));
            }

        } else {

            // Explore left and right subtrees
            dfs(root.left, remaining - root.val, path, result);

            dfs(root.right, remaining - root.val, path, result);
        }

        // Backtracking: remove current node
        path.remove(path.size() - 1);
    }
}
