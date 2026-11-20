class CustomLinkedList{
    
    //Node Representation
    static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;    
        }
    }

    //creating a pointer for head
    private Node head;

    //add item at start of linked list

    public void insertAtStart(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    //Insert a node at the end of linked list

    public void insertAtEed(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node current = headl
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;
    }

    public void deleteByValue(int key){
        if(head == null){
            System.out.println("List is empty !");
            return;
        }

        if(head == key){
            head = head.next;
            return;
        }

        Node current = head;
        Node prev = null;

        while(current.data != key && current != null){
            prev = current;
            current = curren.next;
        }
        if (current == null) {
            System.out.println("Value " + key + " not found.");
            return;
        }

        // Unlink the node from the list
        prev.next = current.next;
    }

       // Search for a value in the list
    public boolean search(int key) {
        Node current = head;
        while (current != null) {
            if (current.data == key) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Print all elements in the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }




}