package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.SlotBooking;

public interface SlotBookingService {

	public SlotBooking addSlot(SlotBooking slot);
	public SlotBooking getSlotById(long id);
	public SlotBooking updateSlot(SlotBooking slot);
	public long deleteSlot(long id);
	public List<SlotBooking> getAllSlot();
}
