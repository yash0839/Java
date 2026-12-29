package Collection.List;

import java.util.ArrayDeque;
import java.util.Deque;

public class LinkedList {
    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<Integer>();       
        dq.addLast(2);
        dq.addFirst(1);
        dq.addLast(3);

        System.out.println(dq);

        System.out.println(dq.removeFirst());
        System.out.println(dq.removeLast());
    }
    
}
