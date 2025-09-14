import java.util.Scanner;
class BinaryTreeNode{
    int data;
    BinaryTreeNode left;
    BinaryTreeNode right;
    BinaryTreeNode(int data){
    this.data = data;
}
}
class BinaryTreeOperations{
    static Scanner s = new Scanner(System.in);
    static void print(BinaryTreeNode root){
        if(root==null){
            return;
        }else{
        System.out.println(root.data);
        print(root.left);
        print(root.right);
        
    }
}
    static BinaryTreeNode createTree(){
        System.out.println("ENter the data of the parent node or press -1 to exit");
        int data = s.nextInt();
        if(data == -1){
            return null;
        }
        BinaryTreeNode node = new BinaryTreeNode(data);
        System.out.println("Enter the data of the left node for "+data);
        node.left= createTree();
        System.out.println("Enter the data of the right");
        node.right= createTree();
        return node;
    }
}


    public class BinaryTreeDemo {
    public static void main(String[] args) {
        BinaryTreeNode root = BinaryTreeOperations.createTree();
        BinaryTreeOperations.print(root);
        // BinaryTreeNode root = new BinaryTreeNode(10);
        // BinaryTreeNode left = new BinaryTreeNode(20);
        // BinaryTreeNode right  = new BinaryTreeNode(20);
        // root.left = left;
        // root.right = right;
    }
}
