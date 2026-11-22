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
    public List<Integer> preorderTraversal(TreeNode root) {

        ArrayList<Integer> list=new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
         if (root == null) return list;
        st.push(root);
        while(!st.isEmpty()){
            TreeNode top = st.pop();
           
            list.add(top.val);
            if(top.right!=null) st.push(top.right);
            if(top.left!=null) st.push(top.left);
        }
        // pre(root,list);
        // return list;
        return list;
    }
}

//     public static void pre(TreeNode root, ArrayList<Integer> list){
//         if(root == null){
//             return;
//         }
//         list.add(root.val);
//         pre(root.left,list);
//         pre(root.right,list);
//     }
// }