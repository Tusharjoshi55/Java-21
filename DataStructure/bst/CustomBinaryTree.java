class CustomBinaryTree{

    //node representation
    static class Node{
        int data;
        Node right;
        Node left;

        Node(int data){
            this.data = data;
            this.right = right;
            this.left = left;
        }
    }

    private Node root;

    //Insert data

    public void insert(int data){
        root = insertRecursive(root, data);
    }

    //insertion funtion 
    private Node insertResursive(Node current, int data){
        if(current == null){
            return new Node(data);
        }

        if(data < current.data){
            current.left = insertRecursive(current.left, data);
        }
        else if(data > current.data){
            current.right = insertRecursive(current.right, data);
        }

        return current;
    }

}