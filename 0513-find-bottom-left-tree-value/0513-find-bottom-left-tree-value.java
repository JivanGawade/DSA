class Solution {
     int maxDepth = -1;
     int bottomLeft = 0;
     int findBottomLeftValue(TreeNode root) {
        dfs(root, 0);
        return bottomLeft;
    }
    public void dfs(TreeNode node, int depth) {
        if (node == null) return;
        if (depth > maxDepth) {
            maxDepth = depth;
            bottomLeft = node.val;
        }
        dfs(node.left, depth + 1);
        dfs(node.right, depth + 1);
    }
}