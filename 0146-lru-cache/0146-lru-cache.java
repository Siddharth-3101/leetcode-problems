class Node{
    Node next;
    Node prev;
    int val;
    int key;
    Node(){

    }

}
class LRUCache {
    HashMap<Integer,Node> map=new HashMap<>();
    Node head=new Node();
    Node tail=new Node();
    int cap;
    public LRUCache(int capacity) {
        cap=capacity;
        head.next=tail;
        tail.prev=head;
    }
    public void addNode(Node node){
        node.prev=head;
        node.next=head.next;
        head.next.prev=node;
        head.next=node;
    }
    public void removeNode(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }
    public int get(int key) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            removeNode(node);
            addNode(node);
            return node.val;
        }
        return -1;
    }

    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.val=value;
            removeNode(node);
            addNode(node);
        }
        else{
            Node node=new Node();
            node.key=key;
            node.val=value;
            map.put(key,node);
            addNode(node);
            if(map.size()>cap){
                Node rem=tail.prev;
                removeNode(rem);
                map.remove(rem.key);
            }
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */