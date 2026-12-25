package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.StationDto;

@FeignClient(name="station-service")
public interface StationClient {

	@GetMapping("/station/{id}")
	public StationDto getStationId(@PathVariable("id") long id);
}
