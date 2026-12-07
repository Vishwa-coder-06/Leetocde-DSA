class ListNode{
    int key;
    int value;
    ListNode prev;
    ListNode next;
    ListNode(int key, int value){
        this.key=key;
        this.value=value;
        this.prev=null;
        this.next=null;
    }
}
class LRUCache {
    int limit;
    HashMap<Integer,ListNode>mp;
    ListNode head;
    ListNode tail;

    public LRUCache(int capacity) {
       this.limit=capacity;
       this.mp=new HashMap<>();
       this.head=new ListNode(-1,-1);
       this.tail=new ListNode(-1,-1);
       head.next=tail;
       tail.prev=head;
    }
    
    public int get(int key) {
        ListNode node=mp.get(key);
        if(node==null) return -1;
        movetoHead(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(mp.containsKey(key)){
            ListNode node=mp.get(key);
            node.value=value;
            movetoHead(node);
        }
        else {
            ListNode newNode=new ListNode(key,value);
            mp.put(key,newNode);
            addtohead(newNode);
            if(mp.size()>limit){
                ListNode tail=removeTail();
                mp.remove(tail.key);
            }
        }
    }
        private void movetoHead(ListNode node){
            removeNode(node);
            addtohead(node);
        }
        private void addtohead(ListNode node){
            node.next=head.next;
            node.prev=head;
            head.next.prev=node;
            head.next=node;
        }
        private void removeNode(ListNode node){
            node.prev.next=node.next;
            node.next.prev=node.prev;
        }
        private ListNode removeTail(){
            ListNode tailNode=tail.prev;
            removeNode(tailNode);
            return tailNode;
        }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */