import java.util.LinkedList;

class LinkedLists {
    Node head;
    private int size;

    LinkedLists(){
        this.size = 0;
    }

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    
    // add first
    public void addfirst(String data){
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }
    // add mid
    public void addmid (int idx, String data){
        if (idx>size || idx<0) {
            System.out.println("invalid index value");
            return;
        }
        Node newNode = new Node(data);
        size++;
        if (head == null || idx == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }
        Node currNode = head;
        for(int i =1; i<size;i++){
            if (i == idx) {
                Node nextNode = currNode.next;
                currNode.next = newNode;
                newNode.next = nextNode;
                break;
            }
            currNode = currNode.next;
        }
    }

    // add last
    public void addlast (String data){
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }

        currNode.next = newNode;
    }
    // printing list
    public void printList(){
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data +" -> ");
            currNode = currNode.next;
        }

        System.out.println("Null");
    }

    // delete first
    public void delfirst(){
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        head = head.next;
    }

    // delete last
    public void dellast(){
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        if(head.next == null){
            head =null;
            return;
        }

        Node secondLast = head;
        Node lastNode = head.next;
        while (lastNode.next != null) {
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }

        secondLast.next = null;
    }

    // get size
    public int getsize(){
        return size;
    }
    // reverse the list iteratically
    public void reviterate (){
        if (head == null || head.next == null) {
            return;
        }
         
        Node prevNode = head;
        Node currNode = head.next;
        while (currNode != null) {
            Node nextNode = currNode.next;
            currNode.next = prevNode;

            //update
            prevNode = currNode;
            currNode = nextNode;
        }
        head.next = null;
        head = prevNode;
    }
    // reverse list recursively
    public Node revrecursive (Node head){
        if (head == null || head.next == null) {
            return head;
        }
        Node newNode = revrecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newNode;
    }

    public static void main(String[] args) {
        //LinkedList<String> list = new LinkedList<>();
        //list.addFirst("jds");
        //list.addFirst("skjgs");
        //list.addLast("sklksd");
        //list.remove(0);
        
        //System.out.println(list+" ");
        //System.out.println(list.size());
        LinkedLists list = new LinkedLists();
        list.addfirst("a");
        list.addfirst("is");
        list.addlast("List");
        list.addfirst("this");
        list.printList();
        
    
        list.head = list.revrecursive(list.head);
        list.printList();


    }
}