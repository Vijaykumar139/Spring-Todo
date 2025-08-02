package com.example.demo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository // Marks this as a Spring repository component
public interface ToDoRepository extends MongoRepository<ToDo, String> {
    // <ToDo, String> means this repository works with the ToDo object,
    // and the ID of the ToDo object is of type String.
}