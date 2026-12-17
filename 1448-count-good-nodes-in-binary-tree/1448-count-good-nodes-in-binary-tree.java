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
        if(root == null)
            return 0;
        Deque<Entry> stack = new ArrayDeque<>();
        stack.push(new Entry(root, root.val));
        int count = 0;
        while(!stack.isEmpty()){
            Entry entry = stack.pop();
            TreeNode node = entry.node;
            if(node.val >= entry.maxSoFar)
                count++;
            int nextMax = Math.max(entry.maxSoFar, node.val);
            if(node.right != null)
                stack.push(new Entry(node.right, nextMax));
            if(node.left != null)
                stack.push(new Entry(node.left, nextMax));
        }
        return count;
    }
}