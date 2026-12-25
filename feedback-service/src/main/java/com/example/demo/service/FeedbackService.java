package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Feedback;

public interface FeedbackService {

	public Feedback addFeedback(Feedback feedback);
	public Feedback getFeedbackById(long id);
	public Feedback updateFeedback(Feedback feedback);
	public long deleteFeedback(long id);
	public List<Feedback> getAllFeedback();
}
