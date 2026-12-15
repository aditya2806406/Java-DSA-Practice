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
    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null){
            return true;
        }
        if(p==null && q!=null || (p!=null && q==null)){
            return false;
        }
        if(p.val!=q.val){
            return false;
        }
        if(!isSameTree(p.left,q.left)){
            return false;
        }
        if(!isSameTree(p.right,q.right)){
            return false;
        }
        return true;
    }
    public static void main(String[] args){
        TreeNode p=new TreeNode(2);
        p.left=new TreeNode(4);
        p.right=new TreeNode(8);
        TreeNode q=new TreeNode(9);
        q.left=new TreeNode(3);
        q.right=new TreeNode(2);
        System.out.println( isSameTree(p,q));
    }
}