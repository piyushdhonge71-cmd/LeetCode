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
    int preInd = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        return helper(preorder, inorder, 0, inorder.length-1);
    }
    public TreeNode helper(int[] preorder, int[] inorder, int left, int right){
        if(left > right){
            return null;
        }

        TreeNode root = new TreeNode(preorder[preInd]);

        int inInd = search(inorder, preorder[preInd], left, right);
        preInd++;

        root.left = helper(preorder, inorder, left, inInd-1);
        root.right = helper(preorder, inorder, inInd+1, right);
        return root;
    }
    
    public int search( int[] inorder, int key, int left, int right){
        for(int i=left; i<=right; i++){
            if(key == inorder[i]){
                return i;
            }
        }
        return -1;
    }
}