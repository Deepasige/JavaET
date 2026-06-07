package LLClass;

public class classLL {
    private Node head;
    private Node tail;
    private int size;
    void addFirst(int value)
    {
        Node node=new Node(value);
        node.next=head;
        head=node;
        if(tail==null){
            tail=head;
        }
        size++;

    }
    void addlast(int value){
        if(tail==null){
            addFirst(value);
            return;
        }
        Node node=new Node(value);
        tail.next=node;
        tail=node;
        size++;
    }
    void insert(int index,int value)
    {
        if(index==0){
            addFirst(value);
            return;
        }
        if(index==size)
        {
            addlast(value);
            return;
        }
        Node temp=head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        Node node=new Node(value,temp.next);
        temp.next=node;
        size++;
    }
    int deleteFirst()
    {
        if(size==0){
            tail=null;
            return -1;
        }
        int val=head.value;
        head=head.next;
        size--;
        return val;
    }
    Node get(int index){
        Node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp;
    }
    void display()
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.value+" ");
            temp=temp.next;
        }
        System.out.println("end");
    }
    int deleteLast(){
        if(size<=1)
        {
            deleteFirst();
        }
        int val=tail.value;
        Node secondLast=get(size-2);
        tail=secondLast;
        tail.next=null;
        size--;
        return val;
    }
    int delete(int index)
    {
        if(index==0)
        {
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        size--;
        return val;
    }
    private class Node
    {
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }
    public static void main(String[] args) {
       classLL ll=new classLL();

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);
        ll.display();
        ll.addlast(6);
        ll.addlast(7);
        ll.display();
        ll.insert(2,33);
        ll.display();
        System.out.println( ll.deleteFirst());
        ll.display();
        ll.deleteLast();
        ll.display();
        ll.delete(2);
        ll.display();
    }
}
