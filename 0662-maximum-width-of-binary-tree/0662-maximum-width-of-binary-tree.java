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

    class Pair{
        TreeNode first;
        int second;
        Pair(TreeNode first, int second){
            this.first = first;
            this.second = second;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {

        if(root == null) return 0;
        int ans = 0;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        while(!q.isEmpty()){

            int size = q.size();
            int idx = q.peek().second;
            int fi = 0;
            int li = 0;

            for(int i = 0; i < size; i++){

                
                TreeNode node = q.peek().first;
                int curridx = q.peek().second - idx;
                q.remove();

                if(i == 0) fi = curridx;
                if(i == size - 1) li = curridx;
                if(node.left != null){
                    q.add(new Pair(node.left, 2 * curridx + 1));
                }
                if(node.right != null){
                    q.add(new Pair(node.right, 2 * curridx + 2));
                }

            }

            ans = Math.max(ans, li - fi + 1);

        }

        return ans;
        
    }
}