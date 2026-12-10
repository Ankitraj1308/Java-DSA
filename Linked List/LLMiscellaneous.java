public class LLMiscellaneous {
    public static class node{
        int data;
        node next;
        node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static node intersectionnode(node head1,node head2){
        node temp1 = head1;
        node temp2 = head2;
        int s1=0,s2 =0;
        while(temp1!=null){
            s1++;
            temp1=temp1.next;
        }
        while(temp2!=null){
            s2++;
            temp2=temp2.next;
        }
        temp1 = head1;
        temp2 = head2;
        int diff = 0;
        if (s1>s2){
            diff = s1-s2;
            for (int i = 0; i < diff; i++) {
            temp1 = temp1.next;
            }
        }else{
            diff = s2-s1;
            for (int i = 0; i < diff; i++) {
            temp2 = temp2.next;
            }
        }
        while(temp1!=null){
            if(temp1==temp2){
                return temp1;
            }
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return null;
    }


    public static void displayLL(node head){
        node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.print("null");
        System.out.println();
    }
    public static void main(String[] args) {
        node a = new node(1);
        node b = new node(2);
        node c = new node(3);
        node d = new node(4);
        node e = new node(5);
        node f = new node(6);
        node g = new node(7);
        node h = new node(8);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        g.next = h;
        h.next = d;
        displayLL(a);
        displayLL(g);
        System.out.println(intersectionnode(a,g).data);
    }
}
