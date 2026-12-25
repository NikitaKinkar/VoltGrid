package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Feedback;
import com.example.demo.repository.FeedbackRepository;
import com.example.demo.service.FeedbackService;

@Service
public class FeedbackServiceImpl implements FeedbackService {

	private final FeedbackRepository feedbackRepo;
	
	public FeedbackServiceImpl(FeedbackRepository feedbackRepo) {
		super();
		this.feedbackRepo = feedbackRepo;
	}

	@Override
	public Feedback addFeedback(Feedback feedback) {
		
		return feedbackRepo.save(feedback);
	}

	@Override
	public Feedback getFeedbackById(long id) {
		
		return feedbackRepo.findById(id).orElse(null);
	}

	@Override
	public Feedback updateFeedback(Feedback feedback) {
		if(feedbackRepo.existsById(feedback.getId()))
		{
			return feedbackRepo.save(feedback);
		}
		return null;
	}

	@Override
	public long deleteFeedback(long id) {
		if(feedbackRepo.existsById(id))
		{
		 feedbackRepo.deleteById(id);
		 return 1;
		}
		return 0;
	}

	@Override
	public List<Feedback> getAllFeedback() {
		
		return feedbackRepo.findAll();
	}

}
