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
    public int depth(TreeNode root,int x,int dep){
        if(root==null){
            return -1;
        }
        if(root.val==x){
            return dep;
        }
        int left=depth(root.left,x,dep+1);
        if(left!=-1){
            return left;
        }
        int right=depth(root.right,x,dep+1);
        return right;
    }
    public boolean isCousins(TreeNode root, int x, int y) {
        int d1=depth(root,x,0);
        int d2=depth(root,y,0);
        return d1==d2 && !sameParent(root,x,y);
    }
    public boolean sameParent(TreeNode root,int x,int y){
        if(root==null){
            return false;
        }
        if(root.left!=null && root.right!=null){
            if((root.left.val==x && root.right.val==y) || (root.left.val==y && root.right.val==x)){
                return true;
            }
        }
        return sameParent(root.left,x,y) || sameParent(root.right,x,y);
    }
}