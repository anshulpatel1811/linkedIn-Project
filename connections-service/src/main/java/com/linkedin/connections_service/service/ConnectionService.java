package com.linkedin.connections_service.service;

import java.util.List;

import com.linkedin.connections_service.entity.Person;

public interface ConnectionService {
	
	public List<Person> getFirstDegreeConnections(Long userId);
}
