package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Billing;
import com.example.demo.repository.BillingRepository;
import com.example.demo.service.BillingService;

@Service
public class BillingServiceImpl implements BillingService {

	private final BillingRepository billingRepo;
	
	
	public BillingServiceImpl(BillingRepository billingRepo) {
		super();
		this.billingRepo = billingRepo;
	}

	@Override
	public Billing addBilling(Billing billing) {
		
		return billingRepo.save(billing);
	}

	@Override
	public Billing getBillingById(long id) {
		
		return billingRepo.findById(id).orElse(null);
	}

	@Override
	public Billing updateBilling(Billing billing) {
		if(billingRepo.existsById(billing.getId()))
		{
			return billingRepo.save(billing);
		}
		return null;
	}

	@Override
	public long deleteBilling(long id) {
		if(billingRepo.existsById(id))
		{
			billingRepo.deleteById(id);
			return 1;
		}
		return 0;
	}

	@Override
	public List<Billing> getAllBilling() {
		
		return billingRepo.findAll();
	}

}
