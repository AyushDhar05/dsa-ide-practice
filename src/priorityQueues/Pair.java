package priorityQueues;

public class Pair implements Comparable<Pair> {
    private int a;
    private int b;
    
    public Pair(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public int compareTo(Pair arg0) {
        return this.a - arg0.a;
    }

    public String toString() {
        return "muh pair: (" + this.a + ", " + this.b + ")";
    }
}
