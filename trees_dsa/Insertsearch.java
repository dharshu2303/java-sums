public class Insertsearch {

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

    // INORDER
    static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // DELETE
    static Node delete (Node root,int value){
        if(root==null){
            return null;
        }
        if(root.data<value){
            return delete(root.right,value);

        }
        else if(root.data>value){
            return delete(root.left,value);
        }
        else{
            if(root.left==null && root.right==null){
                return null;
            }
            else if(root.left==null){
                return root.right;
            }
            else if(root.right==null){
                return root.left;
            }
            else{
                Node succ=findMin(root.right);
                root.data=succ.data;
                root.right=delete(root.right,succ.data);
            }
        }
        return root;
    }

    // FIND MINIMUM
    static Node findMin(Node root) {

        if (root == null) {
            return null;
        }

        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    //FIND MAX
    static Node findMax(Node root){
        if(root==null){
            return null;
        }
        while(root.right!=null){
            root=root.right;
        }
        return root;
    }

    // SEARCH
    static boolean search(Node root, int key) {

        if (root == null) {
            return false;
        }

        if (key == root.data) {
            return true;
        }

        if (key < root.data) {
            return search(root.left, key);
        }

        return search(root.right, key);
    }

    public static void main(String[] args) {

        Node root = null;

        root = insert(root, 10);
        root = insert(root, 15);
        root = insert(root, 4);
        root = insert(root, 2);
        root = insert(root, 6);
        root = insert(root, 30);

        // SEARCH
        int key = 6;
        if (search(root, key)) {
            System.out.println("Value found");
        } else {
            System.out.println("Value not found");
        }

        // INORDER
        System.out.print("Before deletion: ");
        inorder(root);
        System.out.println();

        // MIN
        Node min = findMin(root);
        System.out.println("Minimum: " + min.data);

        //MAX
    
        Node max = findMax(root);
        System.out.println("Maximum: " + max.data);

        // DEL
        root = delete(root, 10);
        System.out.print("After deletion: ");
        inorder(root);
        System.out.println();
    }
}