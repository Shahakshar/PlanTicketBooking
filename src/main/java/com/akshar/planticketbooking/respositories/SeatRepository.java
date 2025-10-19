package com.akshar.planticketbooking.respositories;

import com.akshar.planticketbooking.models.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {



}
