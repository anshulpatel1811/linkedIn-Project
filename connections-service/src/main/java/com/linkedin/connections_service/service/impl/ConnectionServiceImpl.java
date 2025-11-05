package com.linkedin.connections_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.linkedin.connections_service.entity.Person;
import com.linkedin.connections_service.repository.PersonRepository;
import com.linkedin.connections_service.service.ConnectionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class ConnectionServiceImpl implements ConnectionService{
	
	private final PersonRepository personRepository;

	@Override
	public List<Person> getFirstDegreeConnections(Long userId) {
		log.info("Getting First Degree Connections for user with id : {}",userId);
		return personRepository.getFirstDegreeConnections(userId);
	}

}
