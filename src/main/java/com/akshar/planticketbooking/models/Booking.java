package com.akshar.planticketbooking.models;

import jakarta.persistence.*;

@Table(name = "bookings")
@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long flightId;
    @Column(name = "seatId", nullable = false, unique = true)
    private Long seatId;

    @ManyToOne
    @JoinColumn(name = "userId", insertable = false, updatable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "flightId", insertable = false, updatable = false)
    private Flight flight;

    public Booking() {
    }
    public Booking(Long userId, Long flightId) {
        this.userId = userId;
        this.flightId = flightId;
    }
    public Long getId() {
        return id;
    }
    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public Long getFlightId() {
        return flightId;
    }
    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }
    public Long getSeatId() {
        return seatId;
    }
    public void setSeatId(Long seatId) {
        this.seatId = seatId;
    }

}
