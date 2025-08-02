package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // Marks this as a controller for RESTful services
@RequestMapping("/api/todos") // All endpoints in this class will start with /api/todos
public class ToDoController {

    @Autowired // Spring automatically injects an instance of ToDoRepository
    private ToDoRepository toDoRepository;

    // GET all todos
    @GetMapping
    public List<ToDo> getAllToDos() {
        return toDoRepository.findAll();
    }

    // POST a new todo
    @PostMapping
    public ToDo createToDo(@RequestBody ToDo toDo) {
        return toDoRepository.save(toDo);
    }

    // GET a single todo by ID
    @GetMapping("/{id}")
    public ResponseEntity<ToDo> getToDoById(@PathVariable String id) {
        return toDoRepository.findById(id)
                .map(ResponseEntity::ok) // If found, return 200 OK with the todo
                .orElse(ResponseEntity.notFound().build()); // If not found, return 404 Not Found
    }

    // PUT (update) an existing todo
    @PutMapping("/{id}")
    public ResponseEntity<ToDo> updateToDo(@PathVariable String id, @RequestBody ToDo updatedToDo) {
        return toDoRepository.findById(id)
                .map(existingToDo -> {
                    existingToDo.setTitle(updatedToDo.getTitle());
                    existingToDo.setCompleted(updatedToDo.isCompleted());
                    ToDo savedToDo = toDoRepository.save(existingToDo);
                    return ResponseEntity.ok(savedToDo);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE a todo
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteToDo(@PathVariable String id) {
        return toDoRepository.findById(id)
                .map(toDo -> {
                    toDoRepository.delete(toDo);
                    return ResponseEntity.ok().build(); // Return 200 OK
                })
                .orElse(ResponseEntity.notFound().build());
    }
}