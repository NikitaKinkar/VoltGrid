package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.StationClient;
import com.example.demo.client.UserClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.entity.SlotBooking;
import com.example.demo.service.SlotBookingService;

@RestController
@RequestMapping("/slotbooking")
public class SlotBookingController {

	private final SlotBookingService slotService;
	private final StationClient stationClient;
	private final UserClient userClient;
	private final VehicleClient vehicleClient;
	
	public SlotBookingController(SlotBookingService slotService, StationClient stationClient, UserClient userClient,
			VehicleClient vehicleClient) {
		super();
		this.slotService = slotService;
		this.stationClient = stationClient;
		this.userClient = userClient;
		this.vehicleClient = vehicleClient;
	}
	
	@PostMapping
	public ResponseEntity<?> addSlot(@RequestBody SlotBooking slotbooking)
	{
		try {
			userClient.getUserId(slotbooking.getUserId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not found");
		}
		try {
			vehicleClient.getVehicleId(slotbooking.getVehicleId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle id not found");
		}
		try {
			stationClient.getStationId(slotbooking.getStationId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station id not found");
		}
		slotbooking.setBookingDate(LocalDate.now());
		
		SlotBooking slot = slotService.addSlot(slotbooking);
		return new ResponseEntity<>(slot,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<SlotBooking>> getAllSlot()
	{
      List<SlotBooking> list = slotService.getAllSlot();
      return ResponseEntity.ok(list);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getSlotById(@PathVariable("id") long id)
	{
		SlotBooking slot1 = slotService.getSlotById(id);
		if(slot1==null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(slot1);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> updateSlot(@PathVariable("id") long id,@RequestBody SlotBooking slotbook)
	{
		try {
			userClient.getUserId(slotbook.getUserId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not found");
		}
		try {
			vehicleClient.getVehicleId(slotbook.getVehicleId());
		}
		catch(Exception e){
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vehicle Id not Found");
		}
		try {
			stationClient.getStationId(slotbook.getStationId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Station id not found");
		}
		slotbook.setId(id);
		slotbook.setBookingDate(LocalDate.now());
		SlotBooking slot1 = slotService.updateSlot(slotbook);
		if(slot1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("SlotBooking I'd not Found");
		}
		return ResponseEntity.ok(slot1);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteSlot(@PathVariable("id") long id)
	{
		long status = slotService.deleteSlot(id);
		if(status==0)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
