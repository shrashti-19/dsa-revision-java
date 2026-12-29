import java.util.*;

class Node{
    int key, value;
    Node prev, next;

    public Node(int key, int value){
        this.key = key;
        this.value = value;
    }
}
class LRUCache {
    private Map<Integer, Node> map;
    private Node head, tail;
    private int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        
        map = new HashMap<>();
       
       // Node dummyHead, dummyTail; not local variables already declared as class level
        
        head = new Node(0,0);
        tail = new Node(0,0);


        head.next = tail;
        tail.prev = head;

    }

    public void addToFront(Node node){
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }
    public void removeNode(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    public int get(int key) {
       if(!map.containsKey(key)){
        return -1;
       }

       Node node = map.get(key);
       removeNode(node);
       addToFront(node);

       return node.value;
    }

    public void put(int key, int value) {
      //case:1 key already exists
      if(map.containsKey(key)){
        Node node = map.get(key);
        node.value = value;

        removeNode(node);
        addToFront(node);

        return;
        //further execution stop
      }else{

        //case:2 key doesn't exist and space if available
        if( map.size()<capacity){
            Node node = new Node(key,value);
            addToFront(node);
            map.put(key, node);

        }else{
            // case 3: key doesn't exists and capacity is full so get the lru node from tail.prev as tail is dummy node
            Node lru = tail.prev;
            removeNode(lru);
            map.remove(lru.key);

            Node newNode = new Node(key,value);
            addToFront(newNode);
            map.put(key, newNode);
        }
      }

    }

}