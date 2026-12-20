class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {

        List<Integer> ans = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();

        TreeNode curr = root;

        while (curr != null || !st.isEmpty()) {

            // Step 1: Go to the leftmost node
            while (curr != null) {
                st.push(curr);
                curr = curr.left;
            }

            // Step 2: Pop the node
            curr = st.pop();
            ans.add(curr.val);

            // Step 3: Move to right subtree
            curr = curr.right;
        }

        return ans;
    }
}