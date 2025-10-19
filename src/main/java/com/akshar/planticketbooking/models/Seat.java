package com.akshar.planticketbooking.models;

import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class Seat {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(name = "seatNumber", nullable = false, unique = true)
    private String seatNumber;

    private Long flightId;

    @ManyToOne
    @JoinColumn(name = "flightId", insertable = false, updatable = false)
    private Flight flight;

    public Seat() {
    }

    public Seat(String seatNumber, Long flightId) {
        this.seatNumber = seatNumber;
        this.flightId = flightId;
    }

    public Long getId() {
        return id;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

}
