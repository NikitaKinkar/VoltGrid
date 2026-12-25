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
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.SessionClient;
import com.example.demo.client.StationClient;
import com.example.demo.client.UserClient;
import com.example.demo.entity.Feedback;
import com.example.demo.service.FeedbackService;


@RestController
@RequestMapping("/feedback")
public class FeedbackController {

	private final FeedbackService feedbackService;
	private final SessionClient sessionClient;
	private final UserClient userClient;
	private final StationClient stationClient;
	public FeedbackController(FeedbackService feedbackService, SessionClient sessionClient, UserClient userClient,
			StationClient stationClient) {
		super();
		this.feedbackService = feedbackService;
		this.sessionClient = sessionClient;
		this.userClient = userClient;
		this.stationClient = stationClient;
	}
	@PostMapping
	public ResponseEntity<?> addFeedback(@RequestBody Feedback feedback)
	{
		try {
			userClient.getUserId(feedback.getUserId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User i'd not found");
		}
		try {
			sessionClient.getSessionId(feedback.getSessionId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("session i'd not found");
		}
		try {
			stationClient.getStationId(feedback.getStationId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station i'd not found");
		}
		feedback.setFeedbackDate(LocalDate.now());
		Feedback feedback1 = feedbackService.addFeedback(feedback);
		return new ResponseEntity<>(feedback1,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Feedback>> getAllFeedback()
	{
		List<Feedback> list= feedbackService.getAllFeedback();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getFeedbackById(@PathVariable("id") long id)
	{
		Feedback feedback1 = feedbackService.getFeedbackById(id);
		if(feedback1==null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(feedback1);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> updateFeedback(@PathVariable("id") long id,@RequestBody Feedback feedback)
	{
		try {
		userClient.getUserId(feedback.getUserId());
	}
	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User i'd not found");
	}
	try {
		sessionClient.getSessionId(feedback.getSessionId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Session i'd not found");
	}
	
	try {
		stationClient.getStationId(feedback.getStationId());
	}
	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station i'd not found");
	}
	feedback.setId(id);
	feedback.setFeedbackDate(LocalDate.now());
	Feedback feedback1 = feedbackService.updateFeedback(feedback);
		if(feedback1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Feedback id Not exists");
		}
		return ResponseEntity.ok(feedback1);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteFeedback(@PathVariable("id") long id)
	{
		long status = feedbackService.deleteFeedback(id);
		if(status==0)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
