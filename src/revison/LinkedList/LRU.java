/* we need O(1) time for search insert and delete , so use Hashmap for search and DLL for insert and delete , delete in singly linekd list takes O(n) time so thats why DLL
  will put key value in node itself because we need to store key, node address in hashmap.
  map:    key 1  ───────►  Node(key=1, value=10)
                              ▲
                              │ node.key = 1
  also will take dummy nodes for tail and head.
  need to implemnet set and get methods . in get method what is stored for key- in case of hit return the value after make it most recent.- always use insertATTail in it
  in set method in case of hit make it most recent, delete from list, map and insert(key,value).
  in miss if map.size()< capacity insert(key,value) else delete from head, map and insert(key,value).

public class Solution {

    class Node
    {
        int key,value;
        Node prev,next;
        Node(int key, int value)
        {
            this.key=key;
            this.value=value;
            prev=null;
            next=null;
        }
    }

    HashMap<Integer,Node> map;
    Node head,tail;
    int limit;
    
    public Solution(int capacity) {

        limit=capacity;
        head=new Node(-1,-1);
        tail=new Node(-1,-1);//dummy node

        head.next=tail;
        tail.prev=head;
        map=new HashMap<>();
    }
    
    public int get(int key) {

        //in case of hit
        if(map.containsKey(key))
        {
           Node node=map.get(key);
           delete(node);
           insertAtTail(node);
           return node.value;
        }
        else
         return -1;
        
    }
    
    public void set(int key, int value) {
        //hit
        if(map.containsKey(key))
        {
            Node node=map.get(key);
            delete(node);
            map.remove(node.key);
            insert(key,value);
        }
        //miss
        else
        {
           if(map.size()<limit) 
           {
               insert(key,value);
           }
           else
           {
               Node node=head.next;
               delete(node);
               map.remove(node.key);
               insert(key,value);

           }
        }
    }

    public void delete(Node node)
    {
        node.prev.next=node.next;
        node.next.prev=node.prev;
        node.prev=null;
        node.next=null;
    }

    public void insertAtTail(Node node)
    {
        node.next=tail;
        node.prev=tail.prev;
        tail.prev.next=node;
        tail.prev=node;
       
    }

    public void insert(int key,int value)
    {
        Node newNode=new Node(key,value);
        map.put(key,newNode);
        insertAtTail(newNode);
    }

}
