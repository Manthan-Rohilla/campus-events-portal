package com.easycampus.service;

import com.easycampus.db.EventDAO;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles thread-safe seat booking using synchronized methods.
 */
public class BookingService {

    public static synchronized String bookSeat(int eventId, String studentName) {
        boolean ok = EventDAO.decrementSeat(eventId);
        if (ok) {
            return "Seat booked for " + studentName + " (Thread: " + Thread.currentThread().getName() + ")";
        }
        return "Booking failed: No seats left! (Thread: " + Thread.currentThread().getName() + ")";
    }

    /**
     * Launches 3 threads at the same time to demonstrate thread-safe synchronized booking.
     */
    public static List<String> runThreeThreadsDemo(int eventId) {
        List<String> results = new ArrayList<>();
        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            final int num = i;
            Thread t = new Thread(() -> {
                String msg = bookSeat(eventId, "Student-" + num);
                synchronized (results) {
                    results.add(msg);
                }
            }, "Worker-" + i);
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return results;
    }
}
