package priorityQueues;

import java.util.ArrayList;
import java.util.Collections;

// import priorityQueues.Pair;

public class Main {

    public static void main(String[] args) {
        Pair p1 = new Pair(1, -1);
        Pair p2 = new Pair(-3, 4);
        Pair p3 = new Pair(5, 10);

        var l = new ArrayList<Pair>();
        l.add(p3); l.add(p2); l.add(p1);


        Collections.sort(l, Collections.reverseOrder());

        for(Pair p : l) {
            System.out.println("muh pair: " + p.toString());
        }
    }

}
