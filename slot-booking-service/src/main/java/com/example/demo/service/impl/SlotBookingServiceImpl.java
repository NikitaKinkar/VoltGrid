package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.SlotBooking;
import com.example.demo.repository.SlotBookingRepository;
import com.example.demo.service.SlotBookingService;

@Service
public class SlotBookingServiceImpl implements SlotBookingService {

	private final SlotBookingRepository slotRepo;
	
	public SlotBookingServiceImpl(SlotBookingRepository slotRepo) {
		super();
		this.slotRepo = slotRepo;
	}

	@Override
	public SlotBooking addSlot(SlotBooking slot) {
		SlotBooking slot1 = slotRepo.save(slot);
		if(slot1==null)
		{
			throw new RuntimeException("slot not booked");
		}
		return slot1;
	}

	@Override
	public SlotBooking getSlotById(long id) {
		
		return slotRepo.findById(id).orElse(null);
	}

	@Override
	public SlotBooking updateSlot(SlotBooking slot) {
		if(slotRepo.existsById(slot.getId()))
		{
			return slotRepo.save(slot);
		}
		return null;
	}

	@Override
	public long deleteSlot(long id) {
		if(slotRepo.existsById(id))
		{
		slotRepo.deleteById(id);
		return 1;
		}
		return 0;
	}

	@Override
	public List<SlotBooking> getAllSlot() {
		
		return slotRepo.findAll();
	}

}
