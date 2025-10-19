package com.akshar.planticketbooking.srevices.impl;

import com.akshar.planticketbooking.models.Seat;
import com.akshar.planticketbooking.respositories.SeatRepository;
import com.akshar.planticketbooking.srevices.SeatService;
import org.springframework.stereotype.Service;

@Service
public class SeatServiceImpl implements SeatService {

    private final SeatRepository seatRepository;

    public SeatServiceImpl(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    @Override
    public void addSeat(String seatNumber, Long flightId) {

        seatRepository.save(new Seat(seatNumber, flightId));

    }
}
