package concurrency;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class UnsafeBookingSystem implements BookingSystem{
    AtomicInteger bookCnt = new AtomicInteger(0);
    String[] bookings = new String[100];

    @Override
    public boolean book(int seat, String user){
        if (seat < 1 || seat > 100) {
            throw new IllegalArgumentException("Seats must be between 1 and 100.");
        }
        if(bookings[seat] != null) {
            bookings[seat] = user;
            bookCnt.incrementAndGet();
            return true;
        }
        return false;
    }

    public AtomicInteger getBookCnt() {
        return bookCnt;
    }
}
