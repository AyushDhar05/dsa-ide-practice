package concurrency;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BookingSystem unsafeBS = new UnsafeBookingSystem();
        test();

        BookingSystem syncBS = new SyncBookingSystem();
        
        
        BookingSystem perSeatBK = new PerSeatBookingSystem();
    }

    static void test() throws InterruptedException{
        // Thread t1 = new Thread();
        // Thread t2 = new Thread();

        for(int i = 1; i <= 1000; i++) {
            UnsafeBookingSystem unsafe = new UnsafeBookingSystem();
            Thread t1 = new Thread(() -> unsafe.book(7, "A"));
            Thread t2 = new Thread(() -> unsafe.book(7, "B"));
            t1.start(); t2.start();
            t1.join(); t2.join();
            System.out.println(unsafe.getBookCnt());
        }
    }
}
