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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> l =new LinkedList<>();
        if(root == null) return l;

        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty())
        {
            double sum=0;
            int c=0;
            int s=q.size();
            for(int i=0;i<s;i++)
            {
            TreeNode p=q.poll();
            sum+=p.val;
            c++;
            if(p.left!=null)
            {
                q.offer(p.left);
            }
            if(p.right!=null)
            {
                q.offer(p.right);
            }

                           
            }
            l.add(sum/c);
        }
        return l;
    }
}