public class LLQuestions {
    // Leetcode problems
    // SWAP NODE PAIRS   
    public ListNode swappairs(ListNode head){
        if(head == null || head.next == null){
            return head;
        }

        ListNode curr = head.next.next;

        ListNode prev = head;
        head = head.next;
        head.next = prev;

        while (curr != null && curr.next != null) {
            prev.next = curr.next;
            prev = curr;

            ListNode temp = curr.next.next;
            curr.next.next = curr;
            curr = temp;
        }
        prev.next = curr;
        return head;
    }

    // REMOVE DATA OF NTH POSITION FROM END
    public ListNode removen(ListNode head, int n){
        if (head == null || head.next == null) {
            return null;
        }

        int size;
    
        ListNode curr = head;
        while (curr != null) {
            curr = curr.next;
            size++;
        }

        if(n == size){
            return head.next;
        }

        int x = size - n; 
        ListNode prev = head;
        int i =1;
        while (i < x) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return head;
    }

    // check palindrome
    public ListNode reverse(ListNode head){

        ListNode pre = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nxt = curr.next;
            curr.next = pre;
            pre = curr;
            curr = nxt;
        }
        return head;
    }
    public ListNode findmiddle(ListNode head){
        ListNode hare = head;
        ListNode turtle = head;

        while (hare.next != null && hare.next.next != null) {
            hare = hare.next.next;
            turtle = turtle.next;
        }
        return turtle;
    }
    public boolean isPalindrome(ListNode head){
        if(head == null || head.next == null){
            return true;
        }

        ListNode middle = findmiddle(head);
        ListNode sechalf = reverse(middle.next);
        ListNode firsthalf = head;

        while(sechalf != null){
            if(firsthalf.val == sechalf.val ){
                return true;
            }
            firsthalf = firsthalf.next;
            sechalf = sechalf.next;
        }

        return false;
    }
    //has loopes/cycle in the list
    public boolean hasCycle(ListNode head){
        ListNode hare = head;
        ListNode turtle = head;

        while(hare != null && hare.next != null){
            hare = hare.next.next;
            turtle = turtle.next;

            if(hare ==  turtle){
                return true;
            }
        }
        return false;
    }

    public 

    public static void main(String[] args) {}
}