package com.akshar.planticketbooking.srevices;

public interface BookingService {

    void bookTicket(Long flightId, Long userId, Long seatId);

    void cancelTicket(Long bookingId);

}
