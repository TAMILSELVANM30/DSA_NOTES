/*public class Main{
    public static int countNods (TreeNode root){
        if (root == null) 
            return 0;
        if (root.left == null && root.right == null) 
            return 1;
        return 1 + countNods(root.left) + countNods(root.right);//if return countNods(root.left) + countNods(root.right); this u can find the leaf nodes

            
    }
    
}*/

public class Main{
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) {
            val = x;
            left = null;
            right = null;
        }
    }
    class Tree{
        int data;
        Tree left;
        Tree right;
        Tree(int x);{
        data=x;
        left=null;
        right=null;
    }
    }    
    public static int countNodes(TreeNode root){
        if(root==null){
            return 0;
        }
        return 1+countNodes(root.left)+countNodes(root.right);
    }
public static void main(String[] args) {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(7);
    root.right = new TreeNode(9);
    root.left.left = new TreeNode(2);
    root.left.right = new TreeNode(6);
    root.left.right.left = new TreeNode(5);
    root.left.right.right = new TreeNode(11);
    root.right.right = new TreeNode(9);
    root.right.right.left = new TreeNode(5);
    
    System.out.println("Hello World");
    System.out.println("Number of nodes with two children: " + countNodesWithTwoChildren(root));//count how many nodes are who has 2 childs

}
// Duplicate lines removed
   
System.out.println("Hello World");
}

