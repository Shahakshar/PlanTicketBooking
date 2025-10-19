package com.akshar.planticketbooking;

import com.akshar.planticketbooking.models.Flight;
import com.akshar.planticketbooking.models.User;
import com.akshar.planticketbooking.srevices.BookingService;
import com.akshar.planticketbooking.srevices.FlightService;
import com.akshar.planticketbooking.srevices.SeatService;
import com.akshar.planticketbooking.srevices.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class PlanBookingApplicationTests {

    @Autowired
    private BookingService bookingService;
    @Autowired
    private UserService userService;
    @Autowired
    private FlightService flightService;
    @Autowired
    private SeatService seatService;

    @Test
    void testAddUser() {
        try {
            userService.registerUser(new User("Ak", "123", "Pilot", "Ak123@gmail.com"));
            userService.registerUser(new User("shu", "123", "people", "sh123@gmail.com"));
            userService.registerUser(new User("ha", "123", "people", "ha123@gmail.com"));
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }

    @Test
    void testAddFlight() {
        try {
            flightService.addFlight(new Flight("9001", "Delhi", " Mumbai", "2024-12-01T10:00", "2024-12-01T12:30"));
            flightService.addFlight(new Flight("9002", "Bangalore", "Chennai", "2024-12-02T14:00", "2024-12-02T15:30"));
            flightService.addFlight(new Flight("9003", "Bangalore", "Ahmedabad", "2024-12-03T09:00", "2024-12-03T11:00"));
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Test
    void testAddSeats() {
        try {
            seatService.addSeat("1A", 1L);
            seatService.addSeat("1B", 1L);
            seatService.addSeat("1C", 1L);
            seatService.addSeat("2A", 2L);
            seatService.addSeat("2B", 2L);
            seatService.addSeat("2C", 2L);
            seatService.addSeat("3A", 3L);
            seatService.addSeat("3B", 3L);
            seatService.addSeat("3C", 3L);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Test
    void testBookFlight() {
        Long flightId = 1L;
        Long seatId = 1L;

        // Simulate three users trying to book the same seat
        Long[] userIds = {1L, 2L, 3L};
        List<Thread> threads = getThreads(userIds, flightId, seatId);

        // Start all threads nearly at the same time
        for (Thread t : threads) t.start();

        // Wait for all threads to complete
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private List<Thread> getThreads(Long[] userIds, Long flightId, Long seatId) {
        List<Thread> threads = new ArrayList<>();

        for (Long userId : userIds) {
            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        bookingService.bookTicket(flightId, userId, seatId);
                        System.out.println("✅ User " + userId + " successfully booked seat " + seatId);
                    } catch (Exception e) {
                        System.out.println("❌ User " + userId + " failed: " + e.getMessage());
                    }
                }
            });
            threads.add(thread);
        }
        return threads;
    }
}
