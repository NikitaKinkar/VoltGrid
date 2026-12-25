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

import com.example.demo.entity.Station;
import com.example.demo.service.StationService;

@RestController
@RequestMapping("/station")
public class StationController {

	private final StationService stationService;

	public StationController(StationService stationService) {
		super();
		this.stationService = stationService;
	}
	
	@PostMapping
	public ResponseEntity<Station> addStation(@RequestBody Station station)
	{
		Station station1= stationService.addStation(station);
		return new ResponseEntity<>(station1,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Station>> getAllStation()
	{
		List<Station> list= stationService.getAllStation();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getStationById(@PathVariable("id") long id)
	{
		Station station1 = stationService.getStationById(id);
		if(station1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Station I'd Not Found");
		}
		return ResponseEntity.ok(station1);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> updateStation(@PathVariable("id") long id,@RequestBody Station station)
	{
		station.setId(id);
		Station station1 = stationService.updateStation(station);
		if(station1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Station I'd not Found");
		}
		return ResponseEntity.ok(station1);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteStation(@PathVariable("id") long id)
	{
		long status=stationService.deleteStation(id);
		if(status==0)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
