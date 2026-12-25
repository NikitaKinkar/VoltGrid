package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Station;
import com.example.demo.repository.StationRepository;
import com.example.demo.service.StationService;

@Service
public class StationServiceImpl implements StationService {

	private final StationRepository stationRepo;
	
	public StationServiceImpl(StationRepository stationRepo) {
		super();
		this.stationRepo = stationRepo;
	}

	@Override
	public Station addStation(Station station) {
		
		return stationRepo.save(station);
	}

	@Override
	public Station getStationById(long id) {
		
		return stationRepo.findById(id).orElse(null);
	}

	@Override
	public Station updateStation(Station station) {
		if(stationRepo.existsById(station.getId()))
		{
			return stationRepo.save(station);
		}
		return null;
	}

	@Override
	public long deleteStation(long id) {
		if(stationRepo.existsById(id))
		{
			stationRepo.deleteById(id);
			return 1;
		}
		return 0;
	}

	@Override
	public List<Station> getAllStation() {
		
		return stationRepo.findAll();
	}

}
