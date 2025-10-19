package com.akshar.planticketbooking.srevices;

import com.akshar.planticketbooking.models.Flight;

import java.util.List;

public interface FlightService {

    List<Flight> searchFlights(String source, String destination);

    Flight getFlightDetails(Long flightId);

    void addFlight(Flight flight);

}
