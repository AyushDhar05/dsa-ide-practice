package concurrency;

import java.util.concurrent.atomic.AtomicInteger;

public class SyncBookingSystem implements BookingSystem{
    AtomicInteger bookCnt = new AtomicInteger(0);
    
    @Override
    public boolean book(int seat, String user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'book'");
    }
    
}
