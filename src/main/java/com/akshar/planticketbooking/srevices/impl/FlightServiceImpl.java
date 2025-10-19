package com.akshar.planticketbooking.srevices.impl;

import com.akshar.planticketbooking.models.Flight;
import com.akshar.planticketbooking.respositories.FlightRepository;
import com.akshar.planticketbooking.srevices.FlightService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;
    public FlightServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public List<Flight> searchFlights(String source, String destination) {
        return flightRepository.findBySourceAndDestination(source, destination);
    }

    @Override
    public Flight getFlightDetails(Long flightId) {
        return flightRepository.findById(flightId)
                .orElseThrow(() -> new IllegalArgumentException("Flight with ID " + flightId + " does not exist."));
    }

    @Override
    public void addFlight(Flight flight) {
        flightRepository.save(flight);
    }
}
