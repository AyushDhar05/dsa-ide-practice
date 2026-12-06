package multithreading;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting....");

        Counter counter = new Counter();
        counter.increment();

        Thread thread = new Thread(() -> counter.increment());




        System.out.println(counter.getCnt());
    }
}
