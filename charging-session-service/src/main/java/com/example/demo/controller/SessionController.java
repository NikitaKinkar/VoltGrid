package com.example.demo.controller;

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
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.SlotBookingClient;
import com.example.demo.client.StationClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.entity.Session;
import com.example.demo.service.SessionService;

@RestController
@RequestMapping("/session")
public class SessionController {

	private final SessionService sessionService;
	private final SlotBookingClient slotBookingClient;
	private final StationClient stationClient;
	private final VehicleClient vehicleClient;
	public SessionController(SessionService sessionService, SlotBookingClient slotBookingClient, StationClient stationClient,
			VehicleClient vehicleClient) {
		super();
		this.sessionService = sessionService;
		this.slotBookingClient = slotBookingClient;
		this.stationClient = stationClient;
		this.vehicleClient = vehicleClient;
	}
	
	@PostMapping
	public ResponseEntity<?> addSession(@RequestBody Session session)
	{
		try {
			slotBookingClient.getBookingId(session.getBookingId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking id not found");
		}
		try {
			stationClient.getStationId(session.getStationId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station id not found");
		}
		try {
			vehicleClient.getVehicleId(session.getVehicleId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle Id not found");
		}
		
		Session session1 = sessionService.addSession(session);
		return new ResponseEntity<>(session1,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Session>> getAllSession()
	{
		List<Session> list= sessionService.getAllSession();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getSessionById(@PathVariable("id") long id)
	{
		Session session1 = sessionService.getSessionById(id);
		if(session1==null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(session1);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> updateSession(@PathVariable("id") long id,@RequestBody Session session)
	{
		try {
			slotBookingClient.getBookingId(session.getBookingId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("SlotBooking id not Found");
		}
		try {
			stationClient.getStationId(session.getStationId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Station id not found");
		}
		try {
			vehicleClient.getVehicleId(session.getVehicleId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vehicle Id not found");
		}
		
		session.setId(id);
		Session session1 = sessionService.updateSession(session);
		if(session1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Session id Not exists");
		}
		return ResponseEntity.ok(session1);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteSession(@PathVariable("id") long id)
	{
		long status = sessionService.deleteSession(id);
		if(status==0)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
