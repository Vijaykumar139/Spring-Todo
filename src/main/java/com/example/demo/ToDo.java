package com.example.demo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "todos") // Marks this class as a MongoDB document in the 'todos' collection
@Data // Lombok annotation to automatically generate getters, setters, toString(), etc.
public class ToDo {

    @Id // Marks this field as the primary key
    private String id;

    private String Title;
    private boolean Completed = false; // Default to not completed
}
