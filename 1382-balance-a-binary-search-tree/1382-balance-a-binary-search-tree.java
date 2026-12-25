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

    List<Integer> list = new ArrayList<>();
    
    public TreeNode balanceBST(TreeNode root) {
    
        inOrder(root);

        return  buildTree(0, list.size()-1);
    }

    public TreeNode buildTree(int s, int e){
        if(s > e){
            return null;
        }

        int m = s + (e - s)/2;
        
        TreeNode node = new TreeNode(list.get(m));
        node.left = buildTree(s, m - 1);
        node.right = buildTree(m + 1, e);

        return node;
    }
    
    public void inOrder(TreeNode root){
        if(root == null){
            return;
        }

        inOrder(root.left);
        list.add(root.val);
        inOrder(root.right);
    }

}