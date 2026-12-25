package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.SlotBooking;

public interface SlotBookingRepository extends JpaRepository<SlotBooking, Long> {

}
