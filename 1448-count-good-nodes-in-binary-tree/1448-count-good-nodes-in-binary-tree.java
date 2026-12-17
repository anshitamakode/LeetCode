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
    private static class Entry{
        TreeNode node;
        int maxSoFar;
        Entry(TreeNode node, int maxSoFar){
            this.node = node;
            this.maxSoFar = maxSoFar;
        }
    }
    public int goodNodes(TreeNode root) {
        return count(root, Integer.MIN_VALUE);
    }
    public int count(TreeNode node, int pathMax){
        if(node == null)
            return 0;
        int count = node.val >= pathMax ? 1 : 0;
        int nextMax = Math.max(pathMax, node.val);
        //System.out.println("pathMax "+pathMax+"nextMax "+nextMax);
        return count + count(node.left, nextMax) + count(node.right, nextMax);
    }
}