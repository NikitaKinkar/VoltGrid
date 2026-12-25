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
import com.example.demo.client.UserClient;
import com.example.demo.entity.Billing;
import com.example.demo.service.BillingService;

@RestController
@RequestMapping("/billing")
public class BillingController {

	private final BillingService billingService;
	private final SessionClient sessionClient;
	private final UserClient userClient;
	public BillingController(BillingService billingService, SessionClient sessionClient, UserClient userClient) {
		super();
		this.billingService = billingService;
		this.sessionClient = sessionClient;
		this.userClient = userClient;
	}
	
	@PostMapping
	public ResponseEntity<?> addBilling(@RequestBody Billing billing)
	{
		try {
			userClient.getUserId(billing.getUserId());
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User i'd not found");
		}
		try {
			sessionClient.getSessionId(billing.getSessionId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("session i'd not found");
		}
		billing.setBillingDate(LocalDate.now());
		Billing bill = billingService.addBilling(billing);
		return new ResponseEntity<>(bill,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Billing>> getAllBilling()
	{
		List<Billing> list= billingService.getAllBilling();
		return ResponseEntity.ok(list);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> getBillingById(@PathVariable("id") long id)
	{
		Billing billing1 = billingService.getBillingById(id);
		if(billing1==null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(billing1);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> updateBilling(@PathVariable("id") long id,@RequestBody Billing billing)
	{try {
		userClient.getUserId(billing.getUserId());
	}
	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User i'd not found");
	}
	try {
		sessionClient.getSessionId(billing.getSessionId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Session i'd not found");
	}
	billing.setId(id);
	billing.setBillingDate(LocalDate.now());
	Billing billing1 = billingService.updateBilling(billing);
		if(billing1==null)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Session id Not exists");
		}
		return ResponseEntity.ok(billing1);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteBilling(@PathVariable("id") long id)
	{
		long status = billingService.deleteBilling(id);
		if(status==0)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
}
