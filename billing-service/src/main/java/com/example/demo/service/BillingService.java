package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Billing;

public interface BillingService {

	public Billing addBilling(Billing billing);
	public Billing getBillingById(long id);
	public Billing updateBilling(Billing billing);
	public long deleteBilling(long id);
	public List<Billing> getAllBilling();
}
