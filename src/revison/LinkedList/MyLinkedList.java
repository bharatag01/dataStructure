//Design Linked List

package linkedList;

//search-- N operations
//insert--insert at head/tail
//delete--delete from head/tail
//delete normal also if time permits

public class MyLinkedList {

    private class Node
    {
        int value;
        Node next;
        Node(int x) {
            value = x;
            next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    //O(1)
    public void insertAtHead(int value)
    {
        Node node=new Node(value);
        node.next=head;//if head is null also this condition is valid
        head=node;
        if(tail==null)
        {
            tail=node;
        }
        size++;
    }

    //O(1)
    public boolean deleteAtHead() {
        if (head == null) {
            return false;
        }
        head = head.next;
        if (head == null) {      // the list is now empty
            tail = null;
        }
        size--;
        return true;
    }

    //O(n)
    public boolean search(int element)
    {
        Node temp=head;
        while(temp!=null)
        {
            if(temp.value==element)
            {
                return true;
            }
            temp=temp.next;
        }

        return false;
    }

    //O(1) using tail pointer
    public void insertAtTail(int value)
    {
        Node temp=new Node(value);
        if(head==null)
        {
            head=temp;
            tail=temp;
        }
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    //O(n)
    public boolean deleteAtTail()
    {
        if(head==null)
        {
            return false;
        }
        if(head==tail) //only 1 node
        {
            head=null;
            tail=null;
            size--;
            return true;
        }
        Node temp=head;
        while(temp.next!=tail)
        {
            temp=temp.next;
        }
        temp.next=null;
        tail=temp;
        size--;
        return true;
    }

    //revise this most critical. lot of cases
    public boolean delete(int value)
    {
        if(head==null)
        {
            return false;
        }

        if(head.value==value)
        {
            return deleteAtHead();
        }

        Node temp=head;
        while(temp.next!=null)
        {
            if(temp.next.value==value)
            {
                if(temp.next==tail)
                {
                    tail=temp; //// deleting the last node
                }
                temp.next=temp.next.next;
                size--;
                return true;
            }
            temp=temp.next;
        }
        return false;
    }

    public boolean deleteAtIndex(int index)
    {
        if(index<0 || index>=size)
        {
            return false;
        }
        if(index==0)
        {
            return deleteAtHead();
        }

        Node curr=head;
        for(int i=0;i<index-1;i++)
        {
            curr=curr.next;
        }

        if(curr.next==tail)
        {
            tail=curr;
        }
        curr.next=curr.next.next;
        size--;
        return true;
    }

    public void insertAtIndex(int index,int value)
    {
        if(index<0 || index>size )
            return;
        if(index==0)
        {
            Node temp=new Node(value);
            temp.next=head;
            head=temp;
            if (tail == null) {      // the list was empty: this node is also the tail
                tail = temp;
            }
            size++;
            return;
        }

        Node curr=head;
        for(int i=0;i<index-1;i++)
        {
            curr=curr.next;
        }

        Node temp=new Node(value);
        Node prev=curr.next;
        curr.next=temp;
        temp.next=prev;
        if (curr == tail) {          // we inserted after the last node
            tail = temp;
        }
        size++;
    }

    public boolean isEmpty()
    {
        return size==0;
    }

    public int size()
    {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node cur = head; cur != null; cur = cur.next) {
            sb.append(cur.value);
            if (cur.next != null) {
                sb.append(" -> ");
            }
        }
        return sb.append("]").toString();
    }
}
