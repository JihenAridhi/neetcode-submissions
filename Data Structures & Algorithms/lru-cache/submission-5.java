
class Node {

    int key;
    int val;
    Node prev;
    Node next;
}

class LRUCache {

    Map<Integer, Node> cache;
    int capacity;
    Node head;
    Node tail;

    public LRUCache(int capacity) {
        cache = new HashMap<>();
        this.capacity = capacity;
        head = null;
        tail = null;
    }

    public int get(int key) {
        if (cache.containsKey(key)) {
            Node node = cache.get(key);
            changePosition(node);
            return node.val;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (cache.size() == capacity && !cache.containsKey(key)) {
            Node nextHead = head.next;
            if (nextHead != null) {
                nextHead.prev = null;
            }
            cache.remove(head.key);
            head = nextHead;
        }
        Node node = cache.containsKey(key) ? cache.get(key) : new Node();
        node.key = key;
        node.val = value;
        if (cache.isEmpty()) {
            head = node;
            tail = node;
        }else
            changePosition(node);
        cache.put(key, node);
    }

    public void changePosition(Node node) {
        if (node != tail) {
            if (node.next != null) {
                node.next.prev = node.prev;
                if (node == head) {
                    head = node.next;
                }
            }
            if (node.prev != null) {
                node.prev.next = node.next;
            }
            tail.next = node;
            node.prev = tail;
            node.next = null;
            tail = node;
        }
    }
}
