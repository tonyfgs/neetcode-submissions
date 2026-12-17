class LRUCache {

    public class Node {

        int val;
        int key;
        Node next;
        Node prev;
        public Node( int key, int val){
            this.prev = null;
            this.next = null;
            this.key = key;
            this.val = val;
        }


    }

    HashMap<Integer, Node> map;
    Node left;
    Node right;
    int cap ;
    public LRUCache(int capacity) {
        this.cap = capacity;
        this.map = new HashMap<>();
        this.left = new Node(0, 0);
        this.right = new Node(0, 0);
        left.next = right;
        right.prev = left;
    }


    private void insert(Node node){
        Node mru = right.prev;
        mru.next = node;
        node.prev = mru;
        node.next = right;
        right.prev = node;
    }

    private void remove(Node node){
        Node prevCurrent = node.prev;
        Node nextCurrent = node.next;
        prevCurrent.next = nextCurrent;
        nextCurrent.prev = prevCurrent;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }

        Node node = map.get(key);
        remove(node);
        insert(node);
        return node.val;


        
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            remove(map.get(key));
        }
        
      
        Node newNode = new Node(key, value);
        map.put(key, newNode);
        insert(newNode);

        if(map.size() > cap) {
            Node lru = this.left.next;

            remove(lru);
            map.remove(lru.key);
        }

    }
}
