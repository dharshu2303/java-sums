import java.util.LinkedList;
import java.util.Queue;

public class Traversal {

    static class Node {

        int data;
        Node left, right;

        Node(int data) {        
            this.data = data;
        }
    }

    // INSERT
    static Node insert(Node root, int value) {

        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else {
            root.right = insert(root.right, value);
        }

        return root;
    }

    //preorder
    static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
        
    }

    //inorder
    static void inorder(Node root){
        if(root==null){
            return;
        }
      
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
        
    }

        static void postorder(Node root){
        if(root==null){
            return;
        }
      
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
        
    }
    static void levelorder(Node root){
        if (root==null){
            return;
        }
        Queue<Node> q = new LinkedList<Node>();
        q.add(root);
        while(!q.isEmpty()){
            Node curr=q.poll();
            System.out.print(curr.data+" ");
            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);
            }
        }

    }

    public static void main(String[] args) {

        Node root = null;

        root = insert(root, 10);
        root = insert(root, 15);
        root = insert(root, 4);
        root = insert(root, 2);
        root = insert(root, 6);
        root = insert(root, 30);
        System.out.println("preorder");
        preorder(root);
        System.out.println("Inorder");
        inorder(root);
        System.out.println("post-order");
        postorder(root);
        System.out.println("level-order");

        levelorder(root);
    }
}