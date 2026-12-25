package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.SlotBookingDto;

@FeignClient(name="slot-booking-service")
public interface SlotBookingClient {

	@GetMapping("/slotbooking/{id}")
	public SlotBookingDto getBookingId(@PathVariable("id") long id);
}
