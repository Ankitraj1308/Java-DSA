class NthNodeFromEnd{
    public static node nthFromlast(node head, int n){
        int size = 0;
        node temp = head;
        while(temp.next!=null){
            size++;
            temp = temp.next;
        }
        int nthIdx = size-n+1;
        temp = head;
        for(int i=0; i<nthIdx ; i++){
            temp = temp.next;
        }
        return temp;
    }
    public static node nthFromlast2(node head,int n){
        node slow = head;
        node fast = head;
        for (int i = 1; i <= n; i++) {
            fast = fast.next;
        }
        while(fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }
    public static class node{
        int data;
        node next;
        node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static void main(String[] args) {
        node a = new node(1);
        node b = new node(2);
        node c = new node(3);
        node d = new node(4);
        node e = new node(5);
        node f = new node(6);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        node x = nthFromlast(a, 2);
        node y = nthFromlast2(a, 2);
        System.out.println(x.data);
        System.out.println(y.data);
    }
}