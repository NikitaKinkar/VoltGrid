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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.UserClient;
import com.example.demo.entity.Vehicle;
import com.example.demo.service.VehicleService;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

	private final VehicleService vehicleService;
	private final UserClient userClient;
	public VehicleController(VehicleService vehicleService, UserClient userClient) {
		super();
		this.vehicleService = vehicleService;
		this.userClient = userClient;
	}
	
	@PostMapping
	public ResponseEntity<?> addVehicle(@RequestBody Vehicle vehicle)
	{
		try {
			userClient.getUserId(vehicle.getUserId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User I'd Not Found");
		}
		
		Vehicle vehicle1= vehicleService.addVehicle(vehicle);
		return new ResponseEntity<>(vehicle1,HttpStatus.CREATED);
		
	}
	
	@GetMapping
	public ResponseEntity<List<Vehicle>> getAllVehicle()
	{
		List<Vehicle> vehicle = vehicleService.getAllVehicle();
		return ResponseEntity.ok(vehicle);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getVehicleById(@PathVariable("id") long id)
	{
		Vehicle vehicle1 = vehicleService.getVehicleById(id); 
		if(vehicle1==null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(vehicle1);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> updateVehicle(@PathVariable("id") long id, @RequestBody Vehicle vehicle)
	{
		try {
			userClient.getUserId(vehicle.getUserId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User I'd Not Found");
		}
		vehicle.setId(id);
		Vehicle vehicle1 = vehicleService.updateVehicle(vehicle);
		if(vehicle1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Vehicle i'd Not Exists");
		}
		return ResponseEntity.ok(vehicle1);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteVehicle(@PathVariable("id") long id)
	{
		long status= vehicleService.deleteVehicle(id);
		if(status==0)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
