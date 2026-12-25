package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Station;

public interface StationService {

	public Station addStation(Station station);
	public Station getStationById(long id);
	public Station updateStation(Station station);
	public long deleteStation(long id);
	public List<Station> getAllStation();
}
