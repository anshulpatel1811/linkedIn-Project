package com.linkedin.connections_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import com.linkedin.connections_service.entity.Person;

public interface PersonRepository extends Neo4jRepository<Person, Long>{

	Optional<Person> getByName(String name);
	
	@Query("""
			MATCH (personA:Person)-[:CONNECTS_WITH]-(personB:Person)
			WHERE personA.userId = $userId
			RETURN personB
			""")
	List<Person> getFirstDegreeConnections(Long userId);
	
	/*
	 CREATE 
	  (a:Person {userId: 1, name: 'Amit'}),
	  (b:Person {userId: 2, name: 'Neha'}),
	  (c:Person {userId: 3, name: 'Ravi'}),
	  (d:Person {userId: 4, name: 'Priya'}),
	  (e:Person {userId: 5, name: 'Vikram'}),
	  (f:Person {userId: 6, name: 'Anjali'}),
	  (g:Person {userId: 7, name: 'Suresh'}),
	  (h:Person {userId: 8, name: 'Kavita'}),
	
	  // 🔹 1st-degree connections (Amit → Neha, Ravi)
	  (a)-[:CONNECTS_WITH]->(b),
	  (a)-[:CONNECTS_WITH]->(c),
	
	  // 🔹 2nd-degree connections (through Neha and Ravi)
	  (b)-[:CONNECTS_WITH]->(d),
	  (c)-[:CONNECTS_WITH]->(e),
	
	  // 🔹 3rd-degree connections (friends of friends)
	  (d)-[:CONNECTS_WITH]->(f),
	  (e)-[:CONNECTS_WITH]->(g),
	  (f)-[:CONNECTS_WITH]->(h);
	*/
	
}
