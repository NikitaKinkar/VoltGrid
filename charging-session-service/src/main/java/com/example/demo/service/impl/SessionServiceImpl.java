package com.example.demo.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Session;
import com.example.demo.repository.SessionRepository;
import com.example.demo.service.SessionService;

@Service
public class SessionServiceImpl implements SessionService {

	private final SessionRepository sessionRepo;
	
	public SessionServiceImpl(SessionRepository sessionRepo) {
		super();
		this.sessionRepo = sessionRepo;
	}

	@Override
	public Session addSession(Session session) {
       Session session1 = sessionRepo.save(session);
       if(session1==null)
       {
    	  throw new RuntimeException("Session not created");
       }
		return session1;
	}

	@Override
	public Session getSessionById(long id) {
		
		return sessionRepo.findById(id).orElse(null);
	}

	@Override
	public Session updateSession(Session session) {
	if(sessionRepo.existsById(session.getId())) 
	{
		return sessionRepo.save(session);
	}
		return null;
	}

	@Override
	public long deleteSession(long id) {
     if(sessionRepo.existsById(id))
     {
    	 sessionRepo.deleteById(id);
    	 return 1;
     }
		return 0;
	}

	@Override
	public List<Session> getAllSession() {
		
		return sessionRepo.findAll();
	}

}
