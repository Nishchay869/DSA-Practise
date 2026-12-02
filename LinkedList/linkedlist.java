package LinkedList;

public class linkedlist {
    public static class Node{
        int data;
        Node next;
        public Node(int data){      //constructor
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;             //initial 0
    //addFirst
    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;                                             
        }
        newNode.next = head;
        head = newNode;
    }
    //addLast
    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }
    //add in middle
    public void add(int idx,int data){
        if(idx == 0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);  
        size++;                //add to index
        int i=0;
        Node temp = head;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;;
        
    }
    //remove first
    public int removeFirst(){               
        if(size == 0){
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;

        }
        else if(size ==1){
            int val = head.data;
            head = tail= null;
            size = 0;
            return val;         
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }
    //remove last
    public int removeLast(){
        if(size == 0){
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        }
        else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        Node prev = head;
        for(int i=0;i<size-2;i++){
            prev = prev.next;
        }
        int val = prev.next.data;
        prev.next = null;
        tail= prev;
        size--;
        return val;
    }
    //iterative search for key
    public int search(int key){
        Node temp = head;
        int idx=0;
        while(temp!=null){
            if(temp.data == key){
               return idx; 
            }   
           temp = temp.next;
            idx++;
        }
        
    return -1;
    }
    //recursive search
    public int helper(Node head , int key){
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        int idx = helper(head.next,key);
        if(idx ==-1){
            return -1;
        }
        return idx+1;
    }
    public int recSearch(int key){
        return helper(head,key);
    }
    //reverse the linked list
    public void reversell(){
        Node prev = null;
        Node curr = tail = head;
        Node next;
        while(curr != null){
            next = curr.next;
            curr.next = prev;           //since the old head will become the new tail
            prev = curr;
            curr = next;
        }
        head = prev;                //updates the list's head to this node, completing the reversal.
    }
    //remove nth node from end
    public void removeIthNode(int n){
        int sz = 0;
        Node temp = head;
        while(temp!=null){
            temp = temp.next;
            sz++;
        }
        if(n == sz){
            head = head.next;
        }
        int i =0;
        int iToFind = size-n;
        Node prev = head;
        while(i < iToFind){
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }
    //find mid helper funtion
    public Node findmid(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public boolean checkPalindrome(){
        if(head == null || head.next == null){
            return true;
        }
        Node midNode = findmid(head);
        Node prev = null;
        Node curr = midNode;
        while(curr!=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        //chek palindrome
        Node right = prev;
        Node left = head;
        while(right!=null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right= right.next;
        }
        return true;
    }
    //check linked list is cycle floyd cycle find algorithm
    public static boolean isCycle(){
        Node fast = head;
        Node slow = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
    }

    //Print function
    public void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String args[]){
        linkedlist ll = new linkedlist();
        // ll.print();
        // ll.addFirst(2);
        // ll.print();
        // ll.addFirst(1);
        // ll.print();
        // ll.addLast(1);
        // ll.print();
        // ll.addLast(4);
        // ll.print();
        // ll.add(2,6);
        // ll.print();
        // System.out.println(ll.size);    
        // ll.removeFirst();    
        // ll.print();
        // System.out.println(ll.size); 
        // ll.removeLast();
        // ll.print();
        // System.out.println(ll.size); 
        // System.out.println(ll.search(6)); 
        // System.out.println(ll.recSearch(6)); 
        // System.out.println(ll.recSearch(12)); 
        // // ll.reversell();
        // // ll.print();
        // ll.removeIthNode(2);
        // ll.print();
        // System.out.print(ll.checkPalindrome());
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        System.out.print(ll.isCycle());

       


    }
    
}
