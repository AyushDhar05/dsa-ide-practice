package priorityQueues;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;

// import priorityQueues.Pair;

public class Main {

    public static void main(String[] args) {
        // Pair p1 = new Pair(1, -1);
        // Pair p2 = new Pair(-3, 4);
        // Pair p3 = new Pair(5, 10);

        // var l = new ArrayList<Pair>();
        // l.add(p2); l.add(p3); l.add(p1);


        // Collections.sort(l);

        // for(Pair p : l) {
        //     System.out.println("muh pair: " + p.toString());
        // }

        Deque<Integer> dq = new ArrayDeque<>();
        dq.offerLast(1);
        dq.offerLast(2);
        dq.offerLast(3);
        dq.offerFirst(0);
        dq.offer(7);
        
        System.out.println("-----------");
        System.out.println(dq.toString());
        // for(int val: dq) System.out.println("-> " + val);
    
        System.out.println(dq.peek());
    }

}
