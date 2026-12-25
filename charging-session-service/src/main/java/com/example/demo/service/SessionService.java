package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Session;

public interface SessionService {

	public Session addSession(Session session);
	public Session getSessionById(long id);
	public Session updateSession(Session session);
	public long deleteSession(long id);
	public List<Session> getAllSession();
}
