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

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));
        int ans = 0;

        while(!q.isEmpty()){

            int size = q.size();
            int minIdx = q.peek().second;
            int firsti = 0;
            int lasti = 0;
            for(int i = 0; i < size; i++){

                int currid = q.peek().second - minIdx;
                TreeNode node = q.peek().first;
                q.remove();
                if(i == 0) firsti = currid;
                if(i == size - 1) lasti = currid;
                if(node.left != null){
                    q.add(new Pair(node.left, currid * 2 + 1));
                }
                if(node.right != null){
                    q.add(new Pair(node.right, currid * 2 + 2));
                }

            }
            ans = Math.max(lasti + 1 - firsti, ans);


        }

        return ans;

    }
}