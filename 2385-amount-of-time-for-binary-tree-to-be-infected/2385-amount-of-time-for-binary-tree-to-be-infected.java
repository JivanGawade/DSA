class Pair {
    TreeNode node;
    int dist;
    Pair(TreeNode node, int dist) {
        this.node = node;
        this.dist = dist;
    }
}

class Solution {
    static TreeNode startNode;
    static HashMap<TreeNode, TreeNode> parent;

    public int amountOfTime(TreeNode root, int start) {
        startNode = null;
        parent = new HashMap<>();
        dfs(root, start); 

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(startNode, 0));
        HashSet<TreeNode> burned = new HashSet<>();
        burned.add(startNode);

        int time = 0;
        while (q.size() > 0) {
            Pair front = q.remove();
            int dist = front.dist;
            time = Math.max(time, dist);
            TreeNode node = front.node; 

            if (node.left != null && !burned.contains(node.left)) {
                q.add(new Pair(node.left, dist + 1));
                burned.add(node.left);
            }
            if (node.right != null && !burned.contains(node.right)) {
                q.add(new Pair(node.right, dist + 1));
                burned.add(node.right);
            }
            if (parent.containsKey(node) && !burned.contains(parent.get(node))) {
                q.add(new Pair(parent.get(node), dist + 1));
                burned.add(parent.get(node));
            }
        }
        return time;
    }

    private static void dfs(TreeNode root, int target) {
        if (root == null) return;
        if (root.val == target) startNode = root;
        if (root.left != null) parent.put(root.left, root);
        if (root.right != null) parent.put(root.right, root);
        dfs(root.left, target);
        dfs(root.right, target);
    }
}