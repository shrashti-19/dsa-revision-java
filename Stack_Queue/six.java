class Node{
        int key, value;
        Node prev, next;
        int freq;

        public Node(int key, int value, int freq){
            this.key = key;
            this.value = value;
            this.freq = freq;
        }
    }
class DLL{
    Node head, tail;

    public DLL(){
        head = new Node(0,0,0);
        tail = new Node(0,0,0);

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

    public boolean isEmpty(){
        return head.next == tail;
    }
}

class LFUCache {
    int capacity;
    Map<Integer,Node> keyToNode;
    int minFreq;
    Map<Integer, DLL> freqToList;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        keyToNode = new HashMap<>();
        freqToList = new HashMap<>();

    }
    
    public int get(int key) {
      if(!keyToNode.containsKey(key)){
        return -1;
      }
      Node node = keyToNode.get(key);
      updateFrequency(node);
      return node.value;
    }
    
    public void updateFrequency(Node node){
        //frequency update
        int frequency = node.freq;
        DLL oldList = freqToList.get(frequency);
        oldList.removeNode(node);

        if(frequency== minFreq && oldList.isEmpty()){
            minFreq++;
        }

        node.freq++;
        freqToList.putIfAbsent(node.freq, new DLL());
        freqToList.get(node.freq).addToFront(node);
    }
    public void put(int key, int value) {
        if(capacity==0) return;
        //case1: key exist in the Map
        if(keyToNode.containsKey(key)){
            Node node = keyToNode.get(key);
            node.value = value;
            updateFrequency(node);
            return;
        }else{
            //case2: key doesn't exists and map size< capacity

            if(keyToNode.size()< capacity){
                //space available hai
                Node node = new Node(key,value,1);
               
                keyToNode.put(key,node);

                freqToList.putIfAbsent(1, new DLL());
                freqToList.get(1).addToFront(node);
                minFreq=1;
            }else{
                // space not available eviction
                DLL lfu = freqToList.get(minFreq);
                Node lru = lfu.tail.prev;

                lfu.removeNode(lru);
                if(lfu.isEmpty()){
                    freqToList.remove(minFreq);
    
                }
                keyToNode.remove(lru.key);

                Node newNode = new Node(key,value,1);
               
                keyToNode.put(key,newNode);

                freqToList.putIfAbsent(1, new DLL());
                freqToList.get(1).addToFront(newNode);
                minFreq=1;
            }
        }
    }
}
