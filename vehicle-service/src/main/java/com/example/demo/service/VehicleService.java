package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Vehicle;

public interface VehicleService {

	public Vehicle addVehicle(Vehicle vehicle);
	public Vehicle getVehicleById(long id);
	public Vehicle updateVehicle(Vehicle vehicle);
	public long deleteVehicle(long id);
	public List<Vehicle> getAllVehicle();
}
