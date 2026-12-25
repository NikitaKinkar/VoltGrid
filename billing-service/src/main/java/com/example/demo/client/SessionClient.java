package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.SessionDto;

@FeignClient(name="charging-session-service")
public interface SessionClient {

	@GetMapping("/session/{id}")
	public SessionDto getSessionId(@PathVariable("id") long id);
}
