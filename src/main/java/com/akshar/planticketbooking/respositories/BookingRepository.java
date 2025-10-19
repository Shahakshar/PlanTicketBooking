package com.akshar.planticketbooking.respositories;

import com.akshar.planticketbooking.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("SELECT CASE WHEN COUNT(b) > 0 THEN true ELSE false END FROM Booking b WHERE b.flight.id = :flightId AND b.seatId = :seatId")
    boolean existsByFlightIdAndSeatId(Long flightId, Long seatId);
}
