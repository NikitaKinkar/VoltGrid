package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Vehicle;
import com.example.demo.repository.VehicleRepository;
import com.example.demo.service.VehicleService;

@Service
public class VehicleServiceImpl implements VehicleService {

	private final VehicleRepository vehicleRepo;
	
	public VehicleServiceImpl(VehicleRepository vehicleRepo) {
		super();
		this.vehicleRepo = vehicleRepo;
	}

	@Override
	public Vehicle addVehicle(Vehicle vehicle) {
		Vehicle vehicle1 = vehicleRepo.save(vehicle);
		if(vehicle1==null)
		{
			throw new RuntimeException("Vehicle data not insert");
		}
		return vehicle1;
	}

	@Override
	public Vehicle getVehicleById(long id) {
		
		return vehicleRepo.findById(id).orElse(null);
	}

	@Override
	public Vehicle updateVehicle(Vehicle vehicle) {
	if(vehicleRepo.existsById(vehicle.getId()))
	{
		return vehicleRepo.save(vehicle);
	}
		return null;
	}

	@Override
	public long deleteVehicle(long id) {
		if(vehicleRepo.existsById(id))
		{
			vehicleRepo.deleteById(id);
			return 1;
		}
		return 0;
	}

	@Override
	public List<Vehicle> getAllVehicle() {
		
		return vehicleRepo.findAll();
	}

}
