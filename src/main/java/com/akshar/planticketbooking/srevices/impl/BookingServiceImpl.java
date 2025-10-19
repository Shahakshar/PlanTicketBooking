package com.akshar.planticketbooking.srevices.impl;

import com.akshar.planticketbooking.models.Booking;
import com.akshar.planticketbooking.respositories.BookingRepository;
import com.akshar.planticketbooking.respositories.FlightRepository;
import com.akshar.planticketbooking.respositories.UserRepository;
import com.akshar.planticketbooking.srevices.BookingService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    public BookingServiceImpl(FlightRepository flightRepository, UserRepository userRepository, BookingRepository bookingRepository) {
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public void bookTicket(Long flightId, Long userId, Long seatId) {

        if (!flightRepository.existsById(flightId)) {
            throw new IllegalArgumentException("Flight with ID " + flightId + " does not exist.");
        }
        if (!userRepository.existsById(userId)) {
            throw new IllegalArgumentException("User with ID " + userId + " does not exist.");
        }

        if (bookingRepository.existsByFlightIdAndSeatId(flightId, seatId)) {
            throw new IllegalArgumentException("Seat " + seatId + " on flight " + flightId + " is already booked.");
        }

        // Proceed to create and save the booking
        Booking booking = new Booking();
        booking.setFlightId(flightId);
        booking.setUserId(userId);
        booking.setSeatId(seatId);
        bookingRepository.save(booking);
    }

    @Transactional
    public void cancelTicket(Long bookingId) {

        if (!bookingRepository.existsById(bookingId)) {
            throw new IllegalArgumentException("Booking with ID " + bookingId + " does not exist.");
        }

        bookingRepository.deleteById(bookingId);

    }
}
